package com.example.authentication.domain.usecase

import AuthResult
import com.example.authentication.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
){
    suspend operator fun invoke(
        email: String,
        password: String
    ): AuthResult{
        return repository.login(
            email = email,
            password = password
        )
    }
}