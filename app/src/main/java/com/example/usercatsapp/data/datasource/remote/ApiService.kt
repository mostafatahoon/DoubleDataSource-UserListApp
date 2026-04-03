package com.example.usercatsapp.data.datasource.remote

import com.example.usercatsapp.data.datasource.remote.dto.UsersResponseDto
import kotlinx.coroutines.flow.Flow
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("users")
    suspend fun getUsers(
        @Query("limit") limit: Int = 10,
        @Query("select") fields: String = "firstName,lastName"
    ): UsersResponseDto

}