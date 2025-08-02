package com.example.exploranicaragua.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.exploranicaragua.data.destinos
import com.example.exploranicaragua.ui.screens.*
import com.example.exploranicaragua.ui.components.BottomNavigationBar
import com.example.exploranicaragua.utils.Screen
import kotlinx.coroutines.delay

@Composable
fun MainScreenContainer() {
    var showSplash by remember { mutableStateOf(true) }
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }
    var selectedCategoria by remember { mutableStateOf<String?>(null) }
    var selectedDestino by remember { mutableStateOf<com.example.exploranicaragua.data.DestinoTuristico?>(null) }

    var favoritos by remember { mutableStateOf(setOf<String>()) }

    LaunchedEffect(Unit) {
        delay(2000)
        showSplash = false
    }

    BackHandler(enabled = selectedDestino != null || selectedCategoria != null) {
        when {
            selectedDestino != null -> selectedDestino = null
            selectedCategoria != null -> selectedCategoria = null
        }
    }

    if (showSplash) {
        SplashScreen()
    } else {
        Scaffold(
            bottomBar = {
                BottomNavigationBar(currentScreen = currentScreen, onTabSelected = {
                    currentScreen = it
                    selectedCategoria = null
                    selectedDestino = null
                })
            }
        ) { padding ->
            Box(modifier = Modifier.padding(padding)) {
                when (currentScreen) {
                    is Screen.Home -> {
                        when {
                            selectedDestino != null -> {
                                DetalleDestinoScreen(
                                    destino = selectedDestino!!,
                                    isFavorito = favoritos.contains(selectedDestino!!.id),
                                    onToggleFavorito = { id ->
                                        favoritos = if (favoritos.contains(id)) {
                                            favoritos - id
                                        } else {
                                            favoritos + id
                                        }
                                    },
                                    onBack = { selectedDestino = null }
                                )
                            }
                            selectedCategoria != null -> {
                                CategoriaScreen(categoria = selectedCategoria!!) {
                                    selectedDestino = it
                                }
                            }
                            else -> {
                                HomeScreen { categoria -> selectedCategoria = categoria }
                            }
                        }
                    }
                    is Screen.Favorites -> {
                        FavoritesScreen(
                            favoritosIds = favoritos,
                            onDestinoClick = { id ->
                                selectedDestino = destinos.find { it.id == id }
                                currentScreen = Screen.Home
                            }
                        )
                    }
                    is Screen.Places -> PlacesScreen()
                    is Screen.Auth -> AuthScreen()
                }
            }
        }
    }
}
