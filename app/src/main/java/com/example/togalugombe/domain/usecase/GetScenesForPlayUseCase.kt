package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.model.Scene
import com.example.togalugombe.domain.repository.SceneRepository
import com.example.togalugombe.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetScenesForPlayUseCase @Inject constructor(
    private val repository: SceneRepository
) {
    operator fun invoke(playId: String): Flow<Resource<List<Scene>>> {
        return repository.getScenesForPlay(playId)
    }
}
