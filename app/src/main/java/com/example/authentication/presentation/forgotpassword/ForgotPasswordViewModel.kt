package com.example.authentication.presentation.forgotpassword

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ForgotPasswordViewModel @Inject constructor(): ViewModel(){

    private val _uiState = MutableStateFlow(ForgotPasswordUiState())
    val uiState: StateFlow<ForgotPasswordUiState> = _uiState.asStateFlow()

    fun updateEmail(email: String){
        _uiState.update { currentState ->
            currentState.copy(
                email = email,
                emailError = null,
                successMessage = null,
                errorMessage = null
            )
        }
    }
    fun sendRestLink(){
        val email = _uiState.value.email.trim()
        val emailError = when{
            email.isBlank() ->
                "Email address is required"
            !android.util.Patterns.EMAIL_ADDRESS
                .matcher(email)
                .matches() ->
                    "Enter a valid email address"

            else -> null
        }
        _uiState.update { currentState ->
            currentState.copy(
                emailError = emailError,
                errorMessage = null,
                isLoading = false,
                successMessage =
                    if (emailError == null){
                        "Email is valid. Ready to request a password reset"
                    } else {
                        null
                    }
                )
        }
    }


}