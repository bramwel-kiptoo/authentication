package com.example.authentication.data.repository

import com.example.authentication.data.remote.AuthApi
import com.example.authentication.domain.model.AuthResult
import com.example.authentication.data.remote.dto.ForgotPasswordRequestDto
import com.example.authentication.data.remote.dto.LoginRequestDto
import com.example.authentication.data.remote.dto.RegisterRequestDto
import com.example.authentication.domain.model.User
import com.example.authentication.domain.repository.AuthRepository
import okio.IOException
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
                    AuthResult.Failure("The server returned an empty response.")
                }
            }else {
                AuthResult.Failure("Login failed. Check your details and try again")
            }
        } catch (e: IOException){
            AuthResult.Failure("Network error. Check your internet connection")
        } catch (e: Exception){
            AuthResult.Failure("Something went wrong. Please try again")
        }
    }

    override suspend fun register(
        fullName: String,
        email: String,
        password: String
    ): AuthResult {
        return try {
            val response = authApi.register(
                RegisterRequestDto(fullName, email, password)
            )
            if (response.isSuccessful){
                val data = response.body()

                if (data != null){
                    AuthResult.Success(
                        message = data.message ?: "Registration successful",
                        user = User(
                            id = data.id.orEmpty(),
                            fullName = data.fullName ?: fullName,
                            email = data.email ?: email
                        )
                    )
                } else {
                    AuthResult.Failure("The server return an empty response")
                }
            } else {
                AuthResult.Failure("Registration failed please try again")
            }
        } catch (e: IOException){
            AuthResult.Failure("Network error. Check your internet connection")
        } catch (e: Exception){
            AuthResult.Failure("Something went wrong please try again")
        }
    }

    override suspend fun forgotPassword(email: String): AuthResult {
        return try {
            val response = authApi.forgotPassword(
                ForgotPasswordRequestDto(email)
            )
            if (response.isSuccessful){
                val data = response.body()
                AuthResult.Success(
                    message = data?.email ?: "If the account exists, reset instructions will be sent"
                )
            } else {
                AuthResult.Failure("Unable to process the request. Please try again")
            }
        } catch (e: IOException){
            AuthResult.Failure("Network error. Check your internet connection")
        } catch (e: Exception){
            AuthResult.Failure("Something went wrong. Please try again")
        }
    }
}