package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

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

    Card(modifier = Modifier.padding(12.dp)){
        Column(){
            Row(){
                Text("Título: ")
                Text(videojuego.titulo)
            }
            Row(){
                Text("Descripción: ")
                Text(videojuego.descripcion)
            }
            Row(){
                Text("¿Está disponible?:")
                Text(if(videojuego.disponibilidad)
                        "Sí"
                    else
                        "No")
            }
        }
    }
}

@Composable
fun MostrarLista(){
    LazyColumn(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center){
        items(listaVideojuegos){ videojuego ->
            MostrarVideojuego(videojuego)
        }
    }
}