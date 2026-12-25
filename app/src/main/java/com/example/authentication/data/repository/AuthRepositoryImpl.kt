package com.example.authentication.data.repository

import AuthApi
import AuthResult
import com.example.authentication.data.remote.dto.LoginRequestDto
import com.example.authentication.domain.model.User
import com.example.authentication.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi
): AuthRepository{
    override suspend fun login(
        email: String,
        password: String
    ): AuthResult {
        return try {
            val response = authApi.login(
                LoginRequestDto(email, password)
            )
            if (response.isSuccessful){
                val data = response.body()

                if (data != null) {
                    AuthResult.Success(
                        message = data.message ?: "Login successful",
                        user = User(
                            id = data.id.orEmpty(),
                            fullName = data.fullName.orEmpty(),
                            email = data.email ?: email
                        )
                    )
                }else{
                    AuthResult.Failure("Login failed. Check your details and try again")
                }
            }
        }
    }
}