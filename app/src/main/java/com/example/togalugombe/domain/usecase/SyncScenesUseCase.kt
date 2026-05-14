package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.repository.SceneRepository
import com.example.togalugombe.domain.util.Resource
import javax.inject.Inject

class SyncScenesUseCase @Inject constructor(
    private val repository: SceneRepository
) {
    suspend operator fun invoke(playId: String): Resource<Unit> {
        return repository.syncScenesForPlay(playId)
    }
}
