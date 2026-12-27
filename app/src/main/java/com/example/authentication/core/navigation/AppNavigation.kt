package com.example.authentication.core.navigation

import HomeScreen
import com.example.authentication.presentation.forgotpassword.ForgotPasswordScreen
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.authentication.presentation.login.LoginScreen
import com.example.authentication.presentation.register.RegisterScreen
import kotlinx.serialization.Serializable

@Serializable
data object Login : NavKey

@Serializable
data object Register : NavKey

@Serializable
data object Forgot : NavKey

@Serializable
data object Home: NavKey

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Login)

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryProvider = entryProvider {
            entry<Login> {
                LoginScreen(
                    onNavigateToRegister = {
                        backStack.add(Register)
                    },
                    onNavigateToForgotPassword = {
                        backStack.add(Forgot)
                    }
                )
            }
            entry<Register> {
                RegisterScreen(
                    onNavigateToLogin = {
                        if (backStack.size > 1) {
                            backStack.removeLastOrNull()
                        }
                    }
                )
            }
            entry<Forgot> {
                ForgotPasswordScreen(
                    onNavigateToLogin = {
                        backStack.add(Login)
                    }
                 )
            }
            entry<Home>{
//                HomeScreen()
            }
        }
    )
}
