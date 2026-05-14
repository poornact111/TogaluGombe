package com.example.togalugombe.presentation.puppetscan

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign

@Composable
fun PuppetResultScreen(
    nameEn: String,
    nameKn: String,
    powers: String,
    associatedPlay: String,
    isKannada: Boolean,
    onBack: () -> Unit,
    onBrowseGallery: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (isKannada) "ಗೊಂಬೆ ಫಲಿತಾಂಶ" else "Puppet Result",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
