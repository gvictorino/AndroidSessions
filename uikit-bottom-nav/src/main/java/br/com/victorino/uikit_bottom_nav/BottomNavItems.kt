package br.com.victorino.uikit_bottom_nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
)

data class BottomNav3Item(
    val route: Routes,
    val icon: ImageVector,
    val label: String
)

val bottomNavItems = listOf(
    BottomNavItem("home", Icons.Filled.Home, "Home"),
    BottomNavItem("profile", Icons.Filled.Person, "Profile"),
    BottomNavItem("search", Icons.Filled.Search, "Search")
)

val bottomNav3Items = listOf(
    BottomNav3Item(Routes.Home, Icons.Default.Home, "Home"),
    BottomNav3Item(Routes.Profile, Icons.Default.Person, "Profile"),
    BottomNav3Item(Routes.Search, Icons.Default.Search, "Search"))
