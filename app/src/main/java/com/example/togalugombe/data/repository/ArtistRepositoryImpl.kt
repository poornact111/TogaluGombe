package com.example.togalugombe.data.repository

import com.example.togalugombe.data.local.Converters
import com.example.togalugombe.data.local.dao.ArtistDao
import com.example.togalugombe.data.local.entity.ArtistEntity
import com.example.togalugombe.domain.model.Artist
import com.example.togalugombe.domain.repository.ArtistRepository
import com.example.togalugombe.domain.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ArtistRepositoryImpl @Inject constructor(
    private val artistDao: ArtistDao,
    private val firestore: FirebaseFirestore
) : ArtistRepository {

    private val converters = Converters()

    override fun getArtists(): Flow<Resource<List<Artist>>> {
        return artistDao.getAllArtists().map { entities ->
            val artists = entities.map { it.toDomain() }
            Resource.Success(artists) as Resource<List<Artist>>
        }.catch { e ->
            emit(Resource.Error(e.message ?: "Failed to get artists", e))
        }
    }

    override suspend fun getArtistById(artistId: String): Resource<Artist> {
        return try {
            val entity = artistDao.getArtistById(artistId)
            if (entity != null) {
                Resource.Success(entity.toDomain())
            } else {
                Resource.Error("Artist not found")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error finding artist", e)
        }
    }

    override suspend fun syncArtists(): Resource<Unit> {
        try {
            artistDao.insertArtists(com.example.togalugombe.data.local.DummyData.artists)
            return Resource.Success(Unit)
        } catch (e: Exception) {
            return Resource.Error(e.message ?: "Failed to insert dummy artists", e)
        }
    }

    private fun ArtistEntity.toDomain(): Artist {
        return Artist(
            id = id,
            nameEn = nameEn,
            nameKn = nameKn,
            bioEn = bioEn,
            bioKn = bioKn,
            locationEn = locationEn,
            locationKn = locationKn,
            contactInfo = contactInfo,
            avatarUrl = avatarUrl,
            galleryUrls = converters.toStringList(galleryUrls)
        )
    }
}
