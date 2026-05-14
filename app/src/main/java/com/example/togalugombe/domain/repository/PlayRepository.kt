package com.example.togalugombe.domain.repository

import com.example.togalugombe.domain.model.Play
import com.example.togalugombe.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface PlayRepository {
    fun getPlays(): Flow<Resource<List<Play>>>
    suspend fun syncPlays(): Resource<Unit>
}
