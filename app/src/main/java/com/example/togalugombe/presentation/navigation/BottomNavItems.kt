package com.example.togalugombe.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val labelEn: String,
    val labelKn: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route: Any,
)

val bottomNavItems = listOf(
    BottomNavItem(
        labelEn = "Live Assist",
        labelKn = "ನೇರ ಸಹಾಯ",
        selectedIcon = Icons.Filled.LiveTv,
        unselectedIcon = Icons.Outlined.LiveTv,
        route = LiveAssistRoute,
    ),
    BottomNavItem(
        labelEn = "Puppet Scan",
        labelKn = "ಗೊಂಬೆ ಸ್ಕ್ಯಾನ್",
        selectedIcon = Icons.Filled.QrCodeScanner,
        unselectedIcon = Icons.Outlined.QrCodeScanner,
        route = PuppetScanRoute,
    ),
    BottomNavItem(
        labelEn = "Artist Connect",
        labelKn = "ಕಲಾವಿದ ಸಂಪರ್ಕ",
        selectedIcon = Icons.Filled.Groups,
        unselectedIcon = Icons.Outlined.Groups,
        route = ArtistConnectRoute,
    ),
    BottomNavItem(
        labelEn = "History Feed",
        labelKn = "ಇತಿಹಾಸ",
        selectedIcon = Icons.Filled.VideoLibrary,
        unselectedIcon = Icons.Outlined.VideoLibrary,
        route = HistoryFeedRoute,
    ),
)
