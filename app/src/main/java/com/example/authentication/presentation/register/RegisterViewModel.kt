package com.example.authentication.presentation.register

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(): ViewModel(){

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun updateFullName(value: String){
        _uiState.update { state ->
            state.copy(
                fullName = value,
                fullNameError = null,
                message = null
            )
        }
    }
    fun updateEmail(value: String){
        _uiState.update { state ->
            state.copy(
                email = value,
                emailError = null,
                message = null
            )
        }
    }
    fun updatePassword(value: String){
        _uiState.update { state ->
            state.copy(
                password = value,
                passwordError = null,
                confirmPasswordError = null,
                message = null
            )
        }
    }
    fun updateConfirmPassword(value: String){
        _uiState.update { state ->
            state.copy(
                confirmPassword = value,
                confirmPasswordError = null,
                message = null
            )
        }
    }
    fun togglePasswordVisibility(){
        _uiState.update { state ->
            state.copy(
                isPasswordVisible =  !state.isPasswordVisible
            )
        }
    }

    fun register(){
        val state = _uiState.value

        val fullNameError = when{
            state.fullName.isBlank() ->
                "Full name is required"
            state.fullName.trim().length < 2 ->
                "Enter a valid name"
            else -> null
        }

        val emailError = when {
            state.email.isBlank() ->
                "Email is required"
            !android.util.Patterns.EMAIL_ADDRESS
                .matcher(state.email.trim())
                .matches() ->
                    "Enter a valid email address"

            else -> null
        }

        val passwordError = when{
            state.password.isBlank() ->
                "Password is required"
            state.password.length < 8 ->
                "Password must have at least 8 characters"

            else -> null
        }

        val confirmPasswordError = when{
            state.confirmPassword.isBlank() ->
                "Confirm your password"
            state.password != state.confirmPassword ->
                "Password do not match"

            else -> null
        }

        _uiState.update { state ->
            state.copy(
                fullNameError = fullNameError,
                emailError = emailError,
                passwordError = passwordError,
                confirmPasswordError = confirmPasswordError,
                message = if (
                    fullNameError == null &&
                    emailError == null &&
                    passwordError == null &&
                    confirmPasswordError == null
                ){
                    "Your registration form is valid Backend integration is coming next"
                } else {
                    null
                }
            )
        }
    }
}