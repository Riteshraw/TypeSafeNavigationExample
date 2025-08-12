package com.example.typesafenavigationexample.navigation
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.typesafenavigationexample.auth.ForgotPasswordScreen
import com.example.typesafenavigationexample.auth.LoginScreen
import com.example.typesafenavigationexample.auth.RegistrationScreen


fun NavGraphBuilder.authNavigation(
    navController: NavHostController
) {
    navigation<AuthNav>(
        startDestination = Login
    ) {
        composable<Login> {
            LoginScreen(navController = navController)
        }
        composable<Registration> {
            RegistrationScreen(navController = navController)
        }
        composable<ForgotPassword> {
            ForgotPasswordScreen(navController = navController)
        }
    }
}
