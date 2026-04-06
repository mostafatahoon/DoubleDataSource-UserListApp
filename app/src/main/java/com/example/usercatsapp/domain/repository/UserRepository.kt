package com.example.usercatsapp.domain.repository

import com.example.usercatsapp.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<List<User>>
    suspend fun sendData(data: Map<String, String>): Result<Unit>
}