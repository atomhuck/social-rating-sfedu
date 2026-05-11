package com.example.socialratingsfedu.api

import com.example.socialratingsfedu.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<User>

    @GET("profile/{userId}")
    suspend fun getProfile(@Path("userId") userId: Long): Response<User>

    @GET("history/{userId}")
    suspend fun getHistory(@Path("userId") userId: Long): List<HistoryItem>

    @GET("leaderboard")
    suspend fun getLeaderboard(): List<User>

    @POST("promo/activate")
    suspend fun activatePromo(@Body request: PromoRequest): Response<MessageResponse>
}
