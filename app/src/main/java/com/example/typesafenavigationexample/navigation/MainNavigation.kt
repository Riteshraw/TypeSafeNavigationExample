package com.example.typesafenavigationexample.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.typesafenavigationexample.main.AboutUsScreen
import com.example.typesafenavigationexample.main.HistoryScreen
import com.example.typesafenavigationexample.main.ProfileScreen
import com.example.typesafenavigationexample.main.ScanScreen

fun NavGraphBuilder.mainNavigation(navController: NavHostController) {
    navigation<MainNav>(
        startDestination = Scan
    ) {
        composable<Scan> {
            ScanScreen()
        }
        composable<History> {
            HistoryScreen()
        }
        composable<Profile> {
            ProfileScreen()
        }
        composable<AboutUs> {
            AboutUsScreen()
        }
    }
}
