package com.example.togalugombe.domain.model

data class Artist(
    val id: String,
    val nameEn: String,
    val nameKn: String,
    val bioEn: String,
    val bioKn: String,
    val locationEn: String,
    val locationKn: String,
    val contactInfo: String,
    val avatarUrl: String,
    val galleryUrls: List<String>
)
