package com.example.exploranicaragua.data

import com.example.exploranicaragua.R

val categorias = listOf(
    CategoriaDestino("Playas", R.drawable.playa),
    CategoriaDestino("Volcanes", R.drawable.volcan),
    CategoriaDestino("Cultura", R.drawable.cultura),
    CategoriaDestino("Gastronomía", R.drawable.gastronomia),
    CategoriaDestino("Montañas", R.drawable.montana),
    CategoriaDestino("Ciudades", R.drawable.ciudad)
)

val destinos = listOf(
    DestinoTuristico("p1", "San Juan del Sur", "Hermosa playa en el Pacífico.", "Rivas", "08:00 - 18:00", null, R.drawable.playa, "Playas"),
    DestinoTuristico("p2", "Las Peñitas", "Tranquila playa para surf y descanso.", "León", "08:00 - 18:00", null, R.drawable.playa, "Playas"),
    DestinoTuristico("p3", "Corn Island", "Isla con aguas cristalinas en el Caribe.", "Región Autónoma Atlántico Sur", "Todo el día", "U$5", R.drawable.playa, "Playas"),
    DestinoTuristico("p4", "Pochomil", "Famosa por su extensión y restaurantes.", "Managua", "07:00 - 18:00", null, R.drawable.playa, "Playas"),
    DestinoTuristico("p5", "Playa Maderas", "Ideal para surfistas y mochileros.", "Rivas", "08:00 - 17:00", null, R.drawable.playa, "Playas"),

    DestinoTuristico("v1", "Volcán Masaya", "Volcán activo con cráter visible.", "Masaya", "09:00 - 17:00", "C$100", R.drawable.volcan, "Volcanes"),
    DestinoTuristico("v2", "Volcán Mombacho", "Reserva natural con senderos y miradores.", "Granada", "08:00 - 16:00", "C$150", R.drawable.volcan, "Volcanes"),
    DestinoTuristico("v3", "Volcán Concepción", "Ubicado en la isla de Ometepe.", "Rivas", "06:00 - 17:00", "C$200", R.drawable.volcan, "Volcanes"),
    DestinoTuristico("v4", "Volcán Telica", "Famoso por sus vistas al atardecer.", "León", "07:00 - 17:00", null, R.drawable.volcan, "Volcanes"),
    DestinoTuristico("v5", "Volcán Cerro Negro", "Ideal para sandboarding.", "León", "08:00 - 17:00", "C$80", R.drawable.volcan, "Volcanes"),

    DestinoTuristico("c1", "Museo Nacional", "Historia de Nicaragua desde la colonia.", "Managua", "09:00 - 17:00", "C$50", R.drawable.cultura, "Cultura"),
    DestinoTuristico("c2", "Teatro Nacional Rubén Darío", "Centro cultural principal.", "Managua", "Depende del evento", null, R.drawable.cultura, "Cultura"),
    DestinoTuristico("c3", "Catedral de León", "Patrimonio de la Humanidad.", "León", "09:00 - 18:00", "C$30", R.drawable.cultura, "Cultura"),
    DestinoTuristico("c4", "Ruinas de León Viejo", "Primer asentamiento español.", "León", "08:00 - 16:00", "C$20", R.drawable.cultura, "Cultura"),
    DestinoTuristico("c5", "Mercado de Masaya", "Artesanías y cultura popular.", "Masaya", "08:00 - 18:00", null, R.drawable.cultura, "Cultura"),

    DestinoTuristico("g1", "Comedor Doña Haydée", "Gastronomía nica tradicional.", "Managua", "11:00 - 22:00", null, R.drawable.gastronomia, "Gastronomía"),
    DestinoTuristico("g2", "El Zaguan", "Famoso en Granada por sus carnes.", "Granada", "12:00 - 21:00", null, R.drawable.gastronomia, "Gastronomía"),
    DestinoTuristico("g3", "La Cocina de Doña Martha", "Comida casera típica.", "Estelí", "10:00 - 20:00", null, R.drawable.gastronomia, "Gastronomía"),
    DestinoTuristico("g4", "Mercado Huembes", "Gran variedad de platillos locales.", "Managua", "08:00 - 18:00", null, R.drawable.gastronomia, "Gastronomía"),
    DestinoTuristico("g5", "La Terraza", "Gallo pinto y vigorón en ambiente familiar.", "Chinandega", "09:00 - 21:00", null, R.drawable.gastronomia, "Gastronomía"),

    DestinoTuristico("m1", "Reserva Miraflor", "Montañas, senderismo y comunidad.", "Estelí", "08:00 - 17:00", null, R.drawable.montana, "Montañas"),
    DestinoTuristico("m2", "Cerro Apante", "Subida popular cerca de Matagalpa.", "Matagalpa", "06:00 - 17:00", null, R.drawable.montana, "Montañas"),
    DestinoTuristico("m3", "Macizo de Peñas Blancas", "Biodiversidad y cascadas.", "Jinotega", "07:00 - 17:00", null, R.drawable.montana, "Montañas"),
    DestinoTuristico("m4", "Salto de Estanzuela", "Cascada escondida entre montañas.", "Estelí", "08:00 - 16:00", "C$30", R.drawable.montana, "Montañas"),
    DestinoTuristico("m5", "Cerro Mogotón", "Punto más alto de Nicaragua.", "Nueva Segovia", "07:00 - 17:00", null, R.drawable.montana, "Montañas"),

    DestinoTuristico("ci1", "Granada", "Ciudad colonial a orillas del lago.", "Granada", "Todo el día", null, R.drawable.ciudad, "Ciudades"),
    DestinoTuristico("ci2", "León", "Centro cultural e histórico del país.", "León", "Todo el día", null, R.drawable.ciudad, "Ciudades"),
    DestinoTuristico("ci3", "Managua", "Capital con centros modernos y ruinas.", "Managua", "Todo el día", null, R.drawable.ciudad, "Ciudades"),
    DestinoTuristico("ci4", "Estelí", "Famosa por tabaco, muralismo y montaña.", "Estelí", "Todo el día", null, R.drawable.ciudad, "Ciudades"),
    DestinoTuristico("ci5", "Bluefields", "Ciudad costera multicultural.", "RAAS", "Todo el día", null, R.drawable.ciudad, "Ciudades")
)
