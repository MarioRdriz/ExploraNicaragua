package com.example.exploranicaragua.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.exploranicaragua.data.destinos
import com.example.exploranicaragua.ui.components.DestinoCard
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(favoritosIds: Set<String>, onDestinoClick: (String) -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Favoritos") })
        }
    ) { padding ->
        val destinosFavoritos = destinos.filter { favoritosIds.contains(it.id) }
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(destinosFavoritos) { destino ->
                DestinoCard(destino) {
                    onDestinoClick(destino.id)
                }
            }
        }
    }
}
