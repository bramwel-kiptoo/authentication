package com.example.authentication.presentation.forgotpassword

data class ForgotPasswordUiState(
    val email: String = "",
    val isLoading: Boolean = false,
    val emailError: String? = null,
    val successMessage: String? = null,
    val errorMessage: String? = null
)