package com.example.authentication.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.authentication.domain.model.AuthResult
import com.example.authentication.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
): ViewModel(){
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun updateEmail(email: String){
        _uiState.update { currentState ->
            currentState.copy(
                email = email,
                emailError = null,
                message = null
            )
        }
    }
    fun updatePassword(password: String){
        _uiState.update { currentState ->
            currentState.copy(
                password = password,
                passwordError = null,
                message = null
            )
        }
    }
    fun togglePasswordVisibility(){
        _uiState.update { currentState ->
            currentState.copy(
                isPasswordVisible = !currentState.isPasswordVisible
            )
        }
    }
    fun updateRememberMe(checked: Boolean){
        _uiState.update { currentState ->
            currentState.copy(
                rememberMe = checked
            )
        }
    }
    fun login(){
        val state = _uiState.value
        val emailError = when{
            state.email.isBlank() ->"Email is required"

            !android.util.Patterns.EMAIL_ADDRESS
                .matcher(state.email.trim())
                .matches() ->
                    "Enter a valid email address"
            else -> null
        }
        val passwordError = when{
            state.password.isBlank() ->
                "Password is required"
            else -> null
        }

        _uiState.update {
            it.copy(
                emailError = emailError,
                passwordError = passwordError,
                message = if (
                    emailError == null &&
                    passwordError == null
                ){
                    "Your form is valid. Backend authentication is coming next"
                } else{
                    null
                }
            )
        }

        if (emailError != null || passwordError != null)
            return
        viewModelScope.launch {
                _uiState.update {
                    it.copy(
                        isLoading = true,
                        message = null
                    )
                }
                val result = loginUseCase(
                    email = state.email.trim(),
                    password = state.password
                )
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        message = when(result){
                            is AuthResult.Success -> result.message
                            is AuthResult.Failure -> result.message
                        }
                    )
                }

        }
    }
}