package com.example.togalugombe.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.togalugombe.presentation.navigation.AppNavGraph
import com.example.togalugombe.presentation.navigation.Screen
import com.example.togalugombe.ui.theme.TogaluGombeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TogaluGombeTheme {
                TogaluGombeApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TogaluGombeApp(
    viewModel: MainViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val isKannada by viewModel.isKannada.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Togalu Gombe") },
                actions = {
                    IconButton(onClick = { viewModel.toggleLanguage() }) {
                        Icon(
                            imageVector = Icons.Default.Language,
                            contentDescription = "Toggle Language",
                            tint = if (isKannada) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Text(
                        text = if (isKannada) "ಕನ್ನಡ" else "EN",
                        modifier = Modifier.padding(end = 16.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination

            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.PlayCircle, contentDescription = "Live Assist") },
                    label = { Text(if (isKannada) "ಲೈವ್" else "Live") },
                    selected = currentDestination?.hierarchy?.any { it.route == Screen.LiveAssist::class.qualifiedName } == true,
                    onClick = {
                        navController.navigate(Screen.LiveAssist) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.CameraAlt, contentDescription = "Puppet Scan") },
                    label = { Text(if (isKannada) "ಸ್ಕ್ಯಾನ್" else "Scan") },
                    selected = currentDestination?.hierarchy?.any { it.route == Screen.PuppetScan::class.qualifiedName } == true,
                    onClick = {
                        navController.navigate(Screen.PuppetScan) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.People, contentDescription = "Artist Connect") },
                    label = { Text(if (isKannada) "ಕಲಾವಿದರು" else "Artists") },
                    selected = currentDestination?.hierarchy?.any { it.route == Screen.ArtistConnect::class.qualifiedName } == true,
                    onClick = {
                        navController.navigate(Screen.ArtistConnect) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.History, contentDescription = "History Feed") },
                    label = { Text(if (isKannada) "ಇತಿಹಾಸ" else "History") },
                    selected = currentDestination?.hierarchy?.any { it.route == Screen.HistoryFeed::class.qualifiedName } == true,
                    onClick = {
                        navController.navigate(Screen.HistoryFeed) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        AppNavGraph(
            navController = navController,
            isKannada = isKannada,
            modifier = Modifier.padding(paddingValues)
        )
    }
}
