package com.example.togalugombe.data.repository

import com.example.togalugombe.data.local.Converters
import com.example.togalugombe.data.local.dao.PuppetDao
import com.example.togalugombe.data.local.entity.PuppetEntity
import com.example.togalugombe.domain.model.Puppet
import com.example.togalugombe.domain.repository.PuppetRepository
import com.example.togalugombe.domain.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuppetRepositoryImpl @Inject constructor(
    private val puppetDao: PuppetDao,
    private val firestore: FirebaseFirestore
) : PuppetRepository {

    private val converters = Converters()

    override fun getPuppets(): Flow<Resource<List<Puppet>>> {
        return puppetDao.getAllPuppets().map { entities ->
            val puppets = entities.map { it.toDomain() }
            Resource.Success(puppets) as Resource<List<Puppet>>
        }.catch { e ->
            emit(Resource.Error(e.message ?: "Failed to get puppets", e))
        }
    }

    override suspend fun getPuppetById(puppetId: String): Resource<Puppet> {
        return try {
            val entity = puppetDao.getPuppetById(puppetId)
            if (entity != null) {
                Resource.Success(entity.toDomain())
            } else {
                Resource.Error("Puppet not found")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error finding puppet", e)
        }
    }

    override suspend fun syncPuppets(): Resource<Unit> {
        try {
            puppetDao.insertPuppets(com.example.togalugombe.data.local.DummyData.puppets)
            return Resource.Success(Unit)
        } catch (e: Exception) {
            return Resource.Error(e.message ?: "Failed to insert dummy puppets", e)
        }
    }

    private fun PuppetEntity.toDomain(): Puppet {
        return Puppet(
            id = id,
            nameEn = nameEn,
            nameKn = nameKn,
            powersEn = powersEn,
            powersKn = powersKn,
            symbolism = symbolism,
            associatedPlays = converters.toStringList(associatedPlays),
            imageUrls = converters.toStringList(imageUrls),
            perforationDetail = perforationDetail
        )
    }
}
