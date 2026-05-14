package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.model.Artist
import com.example.togalugombe.domain.repository.ArtistRepository
import com.example.togalugombe.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetArtistsUseCase @Inject constructor(
    private val repository: ArtistRepository
) {
    operator fun invoke(): Flow<Resource<List<Artist>>> {
        return repository.getArtists()
    }
}
