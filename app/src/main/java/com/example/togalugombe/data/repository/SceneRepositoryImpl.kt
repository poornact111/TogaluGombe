package com.example.togalugombe.data.repository

import com.example.togalugombe.data.local.Converters
import com.example.togalugombe.data.local.dao.SceneDao
import com.example.togalugombe.data.local.entity.SceneEntity
import com.example.togalugombe.domain.model.Scene
import com.example.togalugombe.domain.repository.SceneRepository
import com.example.togalugombe.domain.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SceneRepositoryImpl @Inject constructor(
    private val sceneDao: SceneDao,
    private val firestore: FirebaseFirestore
) : SceneRepository {

    private val converters = Converters()

    override fun getScenesForPlay(playId: String): Flow<Resource<List<Scene>>> {
        return sceneDao.getScenesForPlay(playId).map { entities ->
            val scenes = entities.map { it.toDomain() }
            Resource.Success(scenes) as Resource<List<Scene>>
        }.catch { e ->
            emit(Resource.Error(e.message ?: "Failed to get scenes", e))
        }
    }

    override suspend fun syncScenesForPlay(playId: String): Resource<Unit> {
        try {
            sceneDao.insertScenes(com.example.togalugombe.data.local.DummyData.scenes.filter { it.playId == playId })
            return Resource.Success(Unit)
        } catch (e: Exception) {
            return Resource.Error(e.message ?: "Failed to insert dummy scenes", e)
        }
    }

    private fun SceneEntity.toDomain(): Scene {
        return Scene(
            id = id,
            playId = playId,
            sceneNumber = sceneNumber,
            titleEn = titleEn,
            titleKn = titleKn,
            summaryEn = summaryEn,
            summaryKn = summaryKn,
            charactersPresent = converters.toStringList(charactersPresent),
            emotionalTone = emotionalTone
        )
    }
}
