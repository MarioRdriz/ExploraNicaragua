package com.example.exploranicaragua.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.exploranicaragua.data.DestinoTuristico

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleDestinoScreen(
    destino: DestinoTuristico,
    isFavorito: Boolean,
    onToggleFavorito: (String) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(destino.nombre) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = { onToggleFavorito(destino.id) }) {
                        Icon(
                            if (isFavorito) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = "Favorito"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = destino.imagenResId),
                contentDescription = destino.nombre,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(destino.descripcion, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(horizontal = 16.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text("Ubicación: ${destino.ubicacion}", modifier = Modifier.padding(horizontal = 16.dp))
            Text("Horario: ${destino.horario}", modifier = Modifier.padding(horizontal = 16.dp))
            destino.precio?.let {
                Text("Precio: $it", modifier = Modifier.padding(horizontal = 16.dp))
            }
        }
    }
}
