package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.repository.ArtistRepository
import com.example.togalugombe.domain.util.Resource
import javax.inject.Inject

class SyncArtistsUseCase @Inject constructor(
    private val repository: ArtistRepository
) {
    suspend operator fun invoke(): Resource<Unit> {
        return repository.syncArtists()
    }
}
