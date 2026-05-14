package com.example.togalugombe.domain.model

data class Scene(
    val id: String,
    val playId: String,
    val sceneNumber: Int,
    val titleEn: String,
    val titleKn: String,
    val summaryEn: String,
    val summaryKn: String,
    val charactersPresent: List<String>,
    val emotionalTone: String
)
