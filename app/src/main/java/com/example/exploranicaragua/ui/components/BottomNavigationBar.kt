package com.example.exploranicaragua.ui.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.exploranicaragua.utils.Screen

@Composable
fun BottomNavigationBar(currentScreen: Screen, onTabSelected: (Screen) -> Unit) {
    NavigationBar {
        listOf(Screen.Home, Screen.Favorites, Screen.Places, Screen.Auth).forEach { screen ->
            NavigationBarItem(
                icon = { screen.icon() },
                label = { Text(screen.label) },
                selected = currentScreen.route == screen.route,
                onClick = { onTabSelected(screen) }
            )
        }
    }
}
