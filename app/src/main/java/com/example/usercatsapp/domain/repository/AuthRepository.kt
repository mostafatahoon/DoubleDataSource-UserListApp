package com.example.usercatsapp.domain.repository

import com.example.usercatsapp.data.datasource.remote.N8nApiService
import retrofit2.Response
import javax.inject.Inject

interface AuthRepository {
    suspend fun login(username: String, password: String): Response<Unit>
}

class AuthRepositoryImpl @Inject constructor(
    private val api: N8nApiService
) : AuthRepository {

    override suspend fun login(username: String, password: String): Response<Unit> =
        api.login(
            mapOf(
                "username" to username,
                "password" to password
            )
        )
}