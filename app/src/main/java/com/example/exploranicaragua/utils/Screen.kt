package com.example.exploranicaragua.utils

import androidx.compose.runtime.Composable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val label: String, val icon: @Composable () -> Unit) {
    object Home : Screen("home", "Inicio", { Icons.Filled.Home.let { icon -> androidx.compose.material3.Icon(icon, null) } })
    object Favorites : Screen("favorites", "Favoritos", { androidx.compose.material3.Icon(Icons.Filled.Favorite, null) })
    object Places : Screen("places", "Lugares", { androidx.compose.material3.Icon(Icons.Filled.Place, null) })
    object Auth : Screen("auth", "Cuenta", { androidx.compose.material3.Icon(Icons.Filled.Person, null) })
}
