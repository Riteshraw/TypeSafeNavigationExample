package com.example.typesafenavigationexample.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

//Graph Routes
@Serializable
object AuthNav

@Serializable
object MainNav

//Auth Routes
@Serializable
object Login

@Serializable
object Registration

@Serializable
object ForgotPassword

//Home Routes
@Serializable
object Scan

@Serializable
object History

@Serializable
object Profile

@Serializable
object AboutUs

// Helper function to get screen titles
fun getScreenTitle(route: String?): String {
    return when (route) {
        Login::class.qualifiedName -> "Login"
        Registration::class.qualifiedName -> "Registration"
        ForgotPassword::class.qualifiedName -> "Forgot Password"
        Scan::class.qualifiedName -> "Scan"
        History::class.qualifiedName -> "History"
        Profile::class.qualifiedName -> "Profile"
        AboutUs::class.qualifiedName -> "About Us"
        else -> "App"
    }
}

// Main app navigation items for bottom navigation
data class MainNavItem(
    val destination: Any,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

val mainNavigationItems = listOf(
    MainNavItem(
        destination = Scan,
        title = "Scan",
        selectedIcon = Icons.Filled.QrCodeScanner,
        unselectedIcon = Icons.Outlined.QrCodeScanner
    ),
    MainNavItem(
        destination = History,
        title = "History",
        selectedIcon = Icons.Filled.History,
        unselectedIcon = Icons.Outlined.History
    ),
    MainNavItem(
        destination = Profile,
        title = "Profile",
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person
    ),
    MainNavItem(
        destination = AboutUs,
        title = "About Us",
        selectedIcon = Icons.Filled.Info,
        unselectedIcon = Icons.Outlined.Info
    )
)

// Define which screens should show bottom navigation
val mainScreenRoutes = listOf(
    Scan::class.qualifiedName,
    History::class.qualifiedName,
    Profile::class.qualifiedName,
    AboutUs::class.qualifiedName
)

// Define which screens should hide back arrow
val hideBackArrowRoutes = listOf(
    Login::class.qualifiedName,
    Scan::class.qualifiedName
)