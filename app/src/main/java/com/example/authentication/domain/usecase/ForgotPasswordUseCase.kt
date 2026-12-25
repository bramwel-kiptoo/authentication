package com.example.authentication.domain.usecase

import AuthResult
import com.example.authentication.domain.repository.AuthRepository
import javax.inject.Inject

class ForgotPasswordUseCase @Inject constructor(
    private val repository: AuthRepository
){
    suspend operator fun invoke(
        email: String
    ): AuthResult {
        return repository.forgotPassword(
            email = email
        )
    }
}