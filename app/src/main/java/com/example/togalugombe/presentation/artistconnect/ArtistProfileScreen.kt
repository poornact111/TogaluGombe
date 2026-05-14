package com.example.togalugombe.presentation.artistconnect

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtistProfileScreen(
    artistId: String,
    isKannada: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ArtistProfileViewModel = hiltViewModel()
) {
    LaunchedEffect(artistId) {
        viewModel.loadArtist(artistId)
    }

    val state by viewModel.state.collectAsStateWithLifecycle()
    var showMessageDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(text = if (isKannada) "ಕಲಾವಿದರ ಪ್ರೊಫೈಲ್" else "Artist Profile")
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = if (isKannada) "ಹಿಂದೆ" else "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (state.error != null) {
                Text(
                    text = state.error ?: "Unknown error",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center)
                )
            } else if (state.artist != null) {
                val artist = state.artist!!
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Avatar
                    AsyncImage(
                        model = artist.avatarUrl.takeIf { it.isNotBlank() },
                        contentDescription = if (isKannada) artist.nameKn else artist.nameEn,
                        modifier = Modifier
                            .size(150.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Name
                    Text(
                        text = if (isKannada) artist.nameKn else artist.nameEn,
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Location
                    Text(
                        text = if (isKannada) artist.locationKn else artist.locationEn,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Bio
                    Text(
                        text = if (isKannada) artist.bioKn else artist.bioEn,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Contact Button
                    Button(
                        onClick = { showMessageDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(imageVector = Icons.Default.Send, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (isKannada) "ಸಂದೇಶ ಕಳುಹಿಸಿ" else "Send Message")
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Gallery
                    if (artist.galleryUrls.isNotEmpty()) {
                        Text(
                            text = if (isKannada) "ಗ್ಯಾಲರಿ" else "Gallery",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.height(400.dp) // Fixed height since it's nested
                        ) {
                            items(artist.galleryUrls) { url ->
                                AsyncImage(
                                    model = url,
                                    contentDescription = "Gallery Image",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(1f)
                                        .clip(MaterialTheme.shapes.medium),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showMessageDialog) {
        var messageText by remember { mutableStateOf("") }
        
        AlertDialog(
            onDismissRequest = { 
                showMessageDialog = false
                viewModel.resetMessageStatus()
            },
            title = {
                Text(if (isKannada) "ಸಂದೇಶ ಬರೆಯಿರಿ" else "Write a Message")
            },
            text = {
                if (state.messageSent) {
                    Text(if (isKannada) "ಸಂದೇಶವನ್ನು ಯಶಸ್ವಿಯಾಗಿ ಕಳುಹಿಸಲಾಗಿದೆ!" else "Message sent successfully!")
                } else {
                    OutlinedTextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        placeholder = { Text(if (isKannada) "ನಿಮ್ಮ ಸಂದೇಶವನ್ನು ಟೈಪ್ ಮಾಡಿ..." else "Type your message...") }
                    )
                }
            },
            confirmButton = {
                if (state.messageSent) {
                    TextButton(onClick = { 
                        showMessageDialog = false
                        viewModel.resetMessageStatus()
                    }) {
                        Text("OK")
                    }
                } else {
                    Button(
                        onClick = { viewModel.sendMessage(artistId, messageText) },
                        enabled = messageText.isNotBlank()
                    ) {
                        Text(if (isKannada) "ಕಳುಹಿಸು" else "Send")
                    }
                }
            },
            dismissButton = {
                if (!state.messageSent) {
                    TextButton(onClick = { showMessageDialog = false }) {
                        Text(if (isKannada) "ರದ್ದುಮಾಡು" else "Cancel")
                    }
                }
            }
        )
    }
}
