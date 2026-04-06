package com.example.usercatsapp.data.datasource.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface N8nApiService {
    @POST("webhook-test/f6fc440d-3f34-4c5e-9cc6-ee23f19e7dca")
    suspend fun sendData(
        @Body body: Map<String, String>
    ): Response<String>

    @POST("webhook-test/f6fc440d-3f34-4c5e-9cc6-ee23f19e7dca")
    suspend fun login(
        @Body body: Map<String, String>
    ): Response<Unit>
}