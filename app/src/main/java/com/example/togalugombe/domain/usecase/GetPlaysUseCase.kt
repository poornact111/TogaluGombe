package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.model.Play
import com.example.togalugombe.domain.repository.PlayRepository
import com.example.togalugombe.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPlaysUseCase @Inject constructor(
    private val repository: PlayRepository
) {
    operator fun invoke(): Flow<Resource<List<Play>>> {
        return repository.getPlays()
    }
}
