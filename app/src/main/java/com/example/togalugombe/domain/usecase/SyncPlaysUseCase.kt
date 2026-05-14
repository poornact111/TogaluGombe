package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.repository.PlayRepository
import com.example.togalugombe.domain.util.Resource
import javax.inject.Inject

class SyncPlaysUseCase @Inject constructor(
    private val repository: PlayRepository
) {
    suspend operator fun invoke(): Resource<Unit> {
        return repository.syncPlays()
    }
}
