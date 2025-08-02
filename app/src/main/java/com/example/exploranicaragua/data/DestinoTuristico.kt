package com.example.exploranicaragua.data

data class DestinoTuristico(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val ubicacion: String,
    val horario: String,
    val precio: String?,
    val imagenResId: Int,
    val categoria: String
)
