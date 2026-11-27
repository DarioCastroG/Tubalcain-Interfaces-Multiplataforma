package net.tubalcain.interfacesmultiplataforma.planazoApp.model

data class Evento (
    val nombre: String,
    val categoria: String,
    val fecha: String,
    val emoji: String,
    val descripcion: String,
    val subtitulo: String = "Subtítulo del evento",
    var destacado: Boolean = false
)