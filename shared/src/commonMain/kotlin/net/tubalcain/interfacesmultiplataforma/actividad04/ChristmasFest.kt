package net.tubalcain.interfacesmultiplataforma.actividad04

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Actividad 04. Conserva una captura del estado inicial antes de editar.
private const val PRECIO = 12
private data class Reserva(val nombre: String, val entradas: Int)

@Composable
fun ChristmasFest() {
    var nombre by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("1") }
    var reserva by remember { mutableStateOf<Reserva?>(null) }
    var estado by remember { mutableStateOf("") }
    val numero = cantidad.toIntOrNull() ?: 0

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
            Column(Modifier.systemBarsPadding().width(440.dp).padding(8.dp)) {
                Text("Christmas Fest", color = Color(0xFFBBBBBB), fontSize = 12.sp)
                Text("12 € por entrada", color = Color(0xFFBBBBBB), fontSize = 10.sp)
                TextField(value = nombre, onValueChange = { nombre = it })
                TextField(value = cantidad, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), onValueChange = { cantidad = it })
                Text("Total: ${numero.toLong() * PRECIO} €", fontSize = 11.sp)
                Row {
                    Button(onClick = {
                        if (numero <= 0) {
                            estado = "Error 001. No puedes comprar una cantidad negativa o nula de entradas."
                        } else if (nombre.trim().length<=2) {
                            estado = "Error 002. Debe escribir un nombre con al menos 2 letras."
                        } else if (numero > 6){
                            estado = "Error 003. Sólo se pueden comprar hasta 6 entradas por reserva"
                        }else{
                            //Si no tiene ningún error, reserva
                            reserva = Reserva(nombre, numero)
                            estado = "Reserva completada"
                        }
                    }) { Text("OK") }
                    Button(onClick = {
                        reserva = null
                        nombre = ""
                        cantidad = "1"
                        estado = ""
                    }) { Text("X") }
                }
                if (reserva == null)
                    Text(estado, color = Color.Red)
                else
                    Text(estado, color = Color.Green)
                if (reserva != null)
                    Text("●", color = Color.Green)
                //Como medida de accesibilidad, añado un emoji de prohibido en caso de que haya un error
                //para dejar en claro que es la reserva no se hizo.
                else if (reserva == null && estado.length>1) {
                    Text("\uD83D\uDEAB", color = Color.Red)
                }
            }
        }
    }
}
