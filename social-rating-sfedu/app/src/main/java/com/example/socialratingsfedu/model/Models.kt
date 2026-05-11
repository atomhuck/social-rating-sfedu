package com.example.socialratingsfedu.model

data class User(
    val id: Long? = null,
    val login: String,
    val passwordHash: String? = null,
    val score: Int
)

data class HistoryItem(
    val id: Long? = null,
    val userId: Long,
    val description: String,
    val points: Int,
    val createdAt: String
)

data class LeaderboardEntry(
    val id: Long,
    val login: String,
    val score: Int,
    val rank: Int
)

// Request/Response models
data class LoginRequest(
    val login: String,
    val password: String
)

data class PromoRequest(
    val userId: Long,
    val code: String
)

data class MessageResponse(
    val message: String
)
