package com.example.togalugombe.presentation.liveassist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.togalugombe.domain.model.Scene
import com.example.togalugombe.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SceneViewerScreen(
    playId: String,
    isKannada: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SceneViewerViewModel = hiltViewModel()
) {
    LaunchedEffect(playId) {
        viewModel.initForPlay(playId)
    }

    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(text = if (isKannada) "ದೃಶ್ಯ ವೀಕ್ಷಕ" else "Scene Viewer")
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
            if (state.isLoading && state.scenes.isEmpty()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (state.error != null && state.scenes.isEmpty()) {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = state.error ?: "Unknown error",
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { viewModel.syncScenes(playId) }) {
                        Text(if (isKannada) "ಮರುಪ್ರಯತ್ನಿಸಿ" else "Retry")
                    }
                }
            } else if (state.scenes.isEmpty() && !state.isLoading && !state.isSyncing) {
                Text(
                    text = if (isKannada) "ಯಾವುದೇ ದೃಶ್ಯಗಳಿಲ್ಲ" else "No scenes available",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else if (state.scenes.isNotEmpty()) {
                val pagerState = rememberPagerState(pageCount = { state.scenes.size })

                Column(modifier = Modifier.fillMaxSize()) {
                    // Progress indicator
                    LinearProgressIndicator(
                        progress = {
                            if (state.scenes.isEmpty()) 0f
                            else (pagerState.currentPage + 1).toFloat() / state.scenes.size
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (isKannada) "ದೃಶ್ಯ ${pagerState.currentPage + 1} / ${state.scenes.size}"
                        else "Scene ${pagerState.currentPage + 1} / ${state.scenes.size}",
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 24.dp),
                        pageSpacing = 16.dp
                    ) { page ->
                        SceneCard(
                            scene = state.scenes[page],
                            isKannada = isKannada
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SceneCard(
    scene: Scene,
    isKannada: Boolean,
    modifier: Modifier = Modifier
) {
    val toneColor = when (scene.emotionalTone.lowercase()) {
        "heroic" -> ToneHeroic
        "tragic" -> ToneTragic
        "comic" -> ToneComic
        "romantic" -> ToneRomantic
        "devotional" -> ToneDevotional
        else -> ToneDefault
    }

    val toneLabelEn = scene.emotionalTone.replaceFirstChar { it.uppercase() }
    val toneLabelKn = when (scene.emotionalTone.lowercase()) {
        "heroic" -> "ವೀರ"
        "tragic" -> "ಕರುಣ"
        "comic" -> "ಹಾಸ್ಯ"
        "romantic" -> "ಶೃಂಗಾರ"
        "devotional" -> "ಭಕ್ತಿ"
        else -> toneLabelEn
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight(0.9f),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            // Emotional Tone Badge
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(toneColor.copy(alpha = 0.2f))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = if (isKannada) toneLabelKn else toneLabelEn,
                    style = MaterialTheme.typography.labelSmall,
                    color = toneColor,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Title
            Text(
                text = if (isKannada) scene.titleKn else scene.titleEn,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Summary
            Text(
                text = if (isKannada) scene.summaryKn else scene.summaryEn,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * 1.2f
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Characters section
            if (scene.charactersPresent.isNotEmpty()) {
                Text(
                    text = if (isKannada) "ಪಾತ್ರಗಳು:" else "Characters Present:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    scene.charactersPresent.forEach { character ->
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = SurfaceVariant,
                            border = androidx.compose.foundation.BorderStroke(1.dp, SurfaceBorder)
                        ) {
                            Text(
                                text = character,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                color = ParchmentWhite
                            )
                        }
                    }
                }
            }
        }
    }
}
