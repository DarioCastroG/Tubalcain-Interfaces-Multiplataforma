package net.tubalcain.interfacesmultiplataforma.planazoApp.logic

import net.tubalcain.interfacesmultiplataforma.planazoApp.components.ResumenCategoria
import net.tubalcain.interfacesmultiplataforma.planazoApp.model.Evento
import kotlin.test.Test
import kotlin.test.assertEquals

class CategoriaEventosTest {

    private val eventos = listOf(
        Evento(
            "Festival Urbano", "Música",
            "Sábado", "🎤", "Festival musical"
        ),
        Evento(
            "Torneo EA FC", "Gaming",
            "Viernes", "🎮", "Torneo de videojuegos"
        ),
        Evento(
            "Batalla de DJs", "Música",
            "Sábado", "🎧", "Concurso de DJs"
        )
    )

    @Test
    fun categoriaTodos(){
        val resultado = contarEventosPorCategoria(
            eventos = eventos,
            categoriaElegida = "Todos"
        )
        assertEquals(3,eventos.count())
    }
    @Test
    fun categoriaConResultados(){
        val resultado = contarEventosPorCategoria(
            eventos = eventos,
            categoriaElegida = "Música"
        )
        assertEquals(2, resultado)
    }

    @Test
    fun categoriaSinResultados(){
        val resultado = contarEventosPorCategoria(
            eventos = eventos,
            categoriaElegida = "Deports"
        )
        assertEquals(0,resultado)
    }
}