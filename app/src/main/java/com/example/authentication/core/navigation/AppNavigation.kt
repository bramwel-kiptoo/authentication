package com.example.authentication.core.navigation

import HomeScreen
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import com.example.authentication.presentation.forgotpassword.ForgotPasswordScreen
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.authentication.presentation.login.LoginScreen
import com.example.authentication.presentation.profile.ProfileScreen
import com.example.authentication.presentation.register.RegisterScreen
import com.example.authentication.presentation.settings.SettingsScreen
import kotlinx.serialization.Serializable



@Serializable
data object Login : NavKey

@Serializable
data object Register : NavKey

@Serializable
data object Forgot : NavKey

@Serializable
data object Home: NavKey

@Serializable
data object Profile: NavKey

@Serializable
data object Settings: NavKey

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Home)

    Scaffold(
        bottomBar = {
            NavigationBar{
                NavigationBarItem(
                    selected = backStack.lastOrNull() == Home,
                    onClick = {
                        backStack.add(Home)
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    },
                    label = {
                        Text("Home")
                    }
                )
                NavigationBarItem(
                    selected = backStack.lastOrNull() == Profile,
                    onClick = {
                        backStack.add(Profile)
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profile"
                        )
                    },
                    label = {
                        Text("Profile")
                    }
                )
                NavigationBarItem(
                    selected = backStack.lastOrNull() == Settings,
                    onClick = {
                        backStack.add(Settings)
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings"
                        )
                    },
                    label = {
                        Text("Settings")
                    }
                )
            }
        }
    ){ innerPadding ->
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
                    HomeScreen(
                        onOpenProfile = { backStack.add(Profile) },
                        onOpenSettings = { backStack.add(Settings) },
                        userName = "Bramwel",
                        onNotification = {}
                    )
                }
                entry<Profile>{
                    ProfileScreen()
                }
                entry<Settings> {
                    SettingsScreen()
                }
            },
            modifier = Modifier.padding(innerPadding)
        )

    }


}
