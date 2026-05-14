package com.example.togalugombe.domain.repository

import com.example.togalugombe.domain.model.Puppet
import com.example.togalugombe.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface PuppetRepository {
    fun getPuppets(): Flow<Resource<List<Puppet>>>
    suspend fun getPuppetById(puppetId: String): Resource<Puppet>
    suspend fun syncPuppets(): Resource<Unit>
}
