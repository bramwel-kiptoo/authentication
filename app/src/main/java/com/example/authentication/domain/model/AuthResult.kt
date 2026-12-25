package com.example.authentication.domain.model

sealed interface AuthResult{
    data class Success(
        val message: String,
        val user: User? = null
    ): AuthResult
    data class Failure(
        val message: String
    ): AuthResult
}