package com.example.authentication.data.remote

import com.example.authentication.data.remote.dto.AuthResponseDto
import com.example.authentication.data.remote.dto.ForgotPasswordRequestDto
import com.example.authentication.data.remote.dto.LoginRequestDto
import com.example.authentication.data.remote.dto.RegisterRequestDto
import retrofit2.http.Body
import retrofit2.Response
import retrofit2.http.POST

interface AuthApi{
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): Response<AuthResponseDto>

    @POST("auth/register")
    suspend fun register(
        @Body request: RegisterRequestDto
    ): Response<AuthResponseDto>

    @POST("auth/forgot-password")
    suspend fun forgotPassword(
        @Body request: ForgotPasswordRequestDto
    ): Response<ForgotPasswordRequestDto>
}