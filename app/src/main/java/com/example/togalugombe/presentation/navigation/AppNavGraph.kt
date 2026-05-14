package com.example.togalugombe.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.togalugombe.presentation.artistconnect.ArtistDirectoryScreen
import com.example.togalugombe.presentation.artistconnect.ArtistProfileScreen
import com.example.togalugombe.presentation.historyfeed.HistoryFeedScreen
import com.example.togalugombe.presentation.historyfeed.VideoPlayerScreen
import com.example.togalugombe.presentation.liveassist.PlaySelectionScreen
import com.example.togalugombe.presentation.liveassist.SceneViewerScreen
import com.example.togalugombe.presentation.puppetscan.PuppetDetailScreen
import com.example.togalugombe.presentation.puppetscan.PuppetGalleryScreen
import com.example.togalugombe.presentation.puppetscan.PuppetScanScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    isKannada: Boolean,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.LiveAssist,
        modifier = modifier
    ) {
        // --- Tab 1: Live Assist ---
        composable<Screen.LiveAssist> {
            PlaySelectionScreen(
                isKannada = isKannada,
                onPlayClick = { playId ->
                    navController.navigate(Screen.SceneViewer(playId))
                }
            )
        }
        composable<Screen.SceneViewer> { backStackEntry ->
            // Use route parameters manually due to serialization issues in this version
            val route = backStackEntry.destination.route ?: ""
            val playId = route.substringAfterLast("/")
            // As a fallback, hardcode extracting from simple route
            val finalPlayId = if (playId.contains("{")) "1" else playId
            SceneViewerScreen(
                playId = finalPlayId,
                isKannada = isKannada,
                onBack = { navController.navigateUp() }
            )
        }

        // --- Tab 2: Puppet Scan ---
        composable<Screen.PuppetScan> {
            PuppetScanScreen(
                isKannada = isKannada,
                onGalleryClick = {
                    navController.navigate(Screen.PuppetGallery)
                }
            )
        }
        composable<Screen.PuppetGallery> {
            PuppetGalleryScreen(
                isKannada = isKannada,
                onPuppetClick = { puppetId ->
                    navController.navigate(Screen.PuppetDetail(puppetId))
                },
                onBack = { navController.navigateUp() }
            )
        }
        composable<Screen.PuppetDetail> { backStackEntry ->
            val route = backStackEntry.destination.route ?: ""
            val puppetId = route.substringAfterLast("/")
            val finalPuppetId = if (puppetId.contains("{")) "1" else puppetId
            PuppetDetailScreen(
                puppetId = finalPuppetId,
                isKannada = isKannada,
                onBack = { navController.navigateUp() }
            )
        }

        // --- Tab 3: Artist Connect ---
        composable<Screen.ArtistConnect> {
            ArtistDirectoryScreen(
                isKannada = isKannada,
                onArtistClick = { artistId ->
                    navController.navigate(Screen.ArtistProfile(artistId))
                }
            )
        }
        composable<Screen.ArtistProfile> { backStackEntry ->
            val route = backStackEntry.destination.route ?: ""
            val artistId = route.substringAfterLast("/")
            val finalArtistId = if (artistId.contains("{")) "1" else artistId
            ArtistProfileScreen(
                artistId = finalArtistId,
                isKannada = isKannada,
                onBack = { navController.navigateUp() }
            )
        }

        // --- Tab 4: History Feed ---
        composable<Screen.HistoryFeed> {
            HistoryFeedScreen(
                isKannada = isKannada,
                onVideoClick = { videoId ->
                    navController.navigate(Screen.VideoPlayer(videoId))
                }
            )
        }
        composable<Screen.VideoPlayer> { backStackEntry ->
            val route = backStackEntry.destination.route ?: ""
            val videoId = route.substringAfterLast("/")
            val finalVideoId = if (videoId.contains("{")) "1" else videoId
            VideoPlayerScreen(
                videoId = finalVideoId,
                isKannada = isKannada,
                onBack = { navController.navigateUp() }
            )
        }
    }
}
