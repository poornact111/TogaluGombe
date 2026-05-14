package com.example.togalugombe.domain.repository

import com.example.togalugombe.domain.model.Scene
import com.example.togalugombe.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface SceneRepository {
    fun getScenesForPlay(playId: String): Flow<Resource<List<Scene>>>
    suspend fun syncScenesForPlay(playId: String): Resource<Unit>
}
