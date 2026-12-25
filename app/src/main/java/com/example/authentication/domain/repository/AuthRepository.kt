package com.example.authentication.domain.repository

import AuthResult

interface AuthRepository{
    suspend fun login(
        email: String,
        password: String
    ): AuthResult

    suspend fun register(
        fullName: String,
        email: String,
        password: String
    ): AuthResult

    suspend fun forgotPassword(
        email: String
    ): AuthResult
}