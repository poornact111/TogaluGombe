package com.example.togalugombe.domain.model

data class Puppet(
    val id: String,
    val nameEn: String,
    val nameKn: String,
    val powersEn: String,
    val powersKn: String,
    val symbolism: String,
    val associatedPlays: List<String>,
    val imageUrls: List<String>,
    val perforationDetail: String
)
