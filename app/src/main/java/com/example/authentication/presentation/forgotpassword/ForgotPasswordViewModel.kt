package com.example.authentication.presentation.forgotpassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.authentication.domain.model.AuthResult
import com.example.authentication.domain.usecase.ForgotPasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ForgotPasswordViewModel @Inject constructor(
    private val forgotPasswordUseCase: ForgotPasswordUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ForgotPasswordUiState())
    val uiState: StateFlow<ForgotPasswordUiState> = _uiState.asStateFlow()

    fun updateEmail(email: String) {
        _uiState.update { currentState ->
            currentState.copy(
                email = email,
                emailError = null,
                successMessage = null,
                errorMessage = null
            )
        }
    }

    fun sendResetLink() {
        val email = _uiState.value.email.trim()
        val emailError = when {
            email.isBlank() -> "Email address is required"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Enter a valid email address"
            else -> null
        }

        if (emailError != null) {
            _uiState.update { currentState ->
                currentState.copy(
                    emailError = emailError,
                    isLoading = false,
                    successMessage = null,
                    errorMessage = null
                )
            }
            return
        }

        _uiState.update { currentState ->
            currentState.copy(
                emailError = null,
                isLoading = true,
                successMessage = null,
                errorMessage = null
            )
        }

        viewModelScope.launch {
            val result = forgotPasswordUseCase(email = email)
            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = false,
                    successMessage = when (result) {
                        is AuthResult.Success -> result.message
                        is AuthResult.Failure -> null
                    },
                    errorMessage = when (result) {
                        is AuthResult.Success -> null
                        is AuthResult.Failure -> result.message
                    }
                )
            }
        }
    }

    fun sendRestLink() {
        if (_uiState.value.isLoading) return
        val current = _uiState.value
        val normalizedEmail = current.email.trim()

        val emailError = when{
            normalizedEmail.isBlank() -> "Enter a valid email"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(normalizedEmail).matches()
            -> "Enter a valid email"

            else -> null
        }
    }
}