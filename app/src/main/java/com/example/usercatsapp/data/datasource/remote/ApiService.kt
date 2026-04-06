package com.example.usercatsapp.data.datasource.remote

import com.example.usercatsapp.data.datasource.remote.dto.UsersResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    @GET("users")
    suspend fun getUsers(
        @Query("limit") limit: Int = 10,
        @Query("select") fields: String = "firstName,lastName"
    ): UsersResponseDto

    @POST("webhook-test/f6fc440d-3f34-4c5e-9cc6-ee23f19e7dca")
    suspend fun sendData(
        @Body body: Map<String, String>
    ): Response<String>

    @POST("webhook-test/f6fc440d-3f34-4c5e-9cc6-ee23f19e7dca")
    suspend fun login(
        @Body body: Map<String, String>
    ): Response<Unit>
}