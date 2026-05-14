package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.model.Artist
import com.example.togalugombe.domain.repository.ArtistRepository
import com.example.togalugombe.domain.util.Resource
import javax.inject.Inject

class GetArtistByIdUseCase @Inject constructor(
    private val repository: ArtistRepository
) {
    suspend operator fun invoke(artistId: String): Resource<Artist> {
        return repository.getArtistById(artistId)
    }
}
