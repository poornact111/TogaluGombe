package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.repository.PuppetRepository
import com.example.togalugombe.domain.util.Resource
import javax.inject.Inject

class SyncPuppetsUseCase @Inject constructor(
    private val repository: PuppetRepository
) {
    suspend operator fun invoke(): Resource<Unit> {
        return repository.syncPuppets()
    }
}
