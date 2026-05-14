package com.example.togalugombe.domain.model

data class Play(
    val id: String,
    val nameEn: String,
    val nameKn: String,
    val description: String,
    val totalScenes: Int,
    val coverImageUrl: String
)
