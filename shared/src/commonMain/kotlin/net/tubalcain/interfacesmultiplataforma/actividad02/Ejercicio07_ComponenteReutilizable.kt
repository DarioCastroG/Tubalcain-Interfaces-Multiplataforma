package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

data class Videojuego(
    val titulo : String,
    val descripcion : String,
    val disponibilidad : Boolean
)

val listaVideojuegos = listOf(
    Videojuego(
        "Half-Life",
            "Un accidente en un laboratorio secreto abre una brecha con otra dimension que ataca a la Tierra",
        true
        ),
    Videojuego(
        "Super Mario Sunshine",
        "Mario debe arreglas el caos que un impostor ha causado en la isla a la que iba de vacaciones",
        false
        ),
    Videojuego(
        "Angry Birds",
        "Un grupo de pájaros cabreados atacan a los malvados cerdos que se han robado sus huevos",
        false
    ),
    Videojuego(
        "Grand Theft Auto IV",
        "Un veterano de guerra huye a Liberty City para dejar su vida bélica atrás y cobrar venganza",
        true
    )
)

@Composable
fun MostrarVideojuego(
    videojuego: Videojuego
){
    val estaDisponible : (String) -> String = {
        if(videojuego.disponibilidad) {
            "Sí"
        }else{
            "No"
        }
    }

    Card(){
        Box(){
            Text("Título: ")
            Text(videojuego.titulo)
        }
        Box(){
            Text("Descripción: ")
            Text(videojuego.descripcion)
        }
        Box(){
            Text("¿Está disponible:")
            Text("$estaDisponible")
        }
    }
}