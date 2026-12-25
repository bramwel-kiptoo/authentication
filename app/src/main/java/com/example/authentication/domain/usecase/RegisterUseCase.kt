package com.example.authentication.domain.usecase

import com.example.authentication.domain.model.AuthResult
import com.example.authentication.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
){
    suspend operator fun invoke(
        fullName: String,
        email: String,
        password: String
    ): AuthResult{
        return repository.register(
            fullName = fullName,
            email = email,
            password = password
        )
    }
}