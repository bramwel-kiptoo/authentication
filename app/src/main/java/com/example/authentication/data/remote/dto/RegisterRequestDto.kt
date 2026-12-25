package com.example.authentication.data.remote.dto

data class RegisterRequestDto(
    val fullName: String,
    val email: String,
    val password: String
)
