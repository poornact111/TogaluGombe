package com.example.togalugombe.domain.model

data class Artisan(
    val id: String,
    val name: String,
    val village: String,
    val specialty: String,
    val yearsExperience: Int,
    val photoUrl: String,
    val contactWhatsApp: String,
    val workshops: List<Workshop>,
    val products: List<MiniaturePuppet>
)

data class Workshop(
    val title: String,
    val date: String,
    val duration: String,
    val price: String,
    val seatsAvailable: Int,
    val description: String = ""
)

data class MiniaturePuppet(
    val name: String,
    val photoUrl: String,
    val price: String,
    val material: String,
    val dimensions: String,
    val description: String = ""
)
