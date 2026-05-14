package com.example.togalugombe.data.repository

import com.example.togalugombe.data.local.dao.PlayDao
import com.example.togalugombe.data.local.entity.PlayEntity
import com.example.togalugombe.domain.model.Play
import com.example.togalugombe.domain.repository.PlayRepository
import com.example.togalugombe.domain.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlayRepositoryImpl @Inject constructor(
    private val playDao: PlayDao,
    private val firestore: FirebaseFirestore
) : PlayRepository {

    override fun getPlays(): Flow<Resource<List<Play>>> {
        return playDao.getAllPlays().map { entities ->
            val plays = entities.map { it.toDomain() }
            Resource.Success(plays) as Resource<List<Play>>
        }.catch { e ->
            emit(Resource.Error(e.message ?: "Failed to get plays", e))
        }
    }

    override suspend fun syncPlays(): Resource<Unit> {
        try {
            playDao.insertPlays(com.example.togalugombe.data.local.DummyData.plays)
            return Resource.Success(Unit)
        } catch (e: Exception) {
            return Resource.Error(e.message ?: "Failed to insert dummy plays", e)
        }
    }

    private fun PlayEntity.toDomain(): Play {
        return Play(
            id = id,
            nameEn = nameEn,
            nameKn = nameKn,
            description = description,
            totalScenes = totalScenes,
            coverImageUrl = coverImageUrl
        )
    }
}
