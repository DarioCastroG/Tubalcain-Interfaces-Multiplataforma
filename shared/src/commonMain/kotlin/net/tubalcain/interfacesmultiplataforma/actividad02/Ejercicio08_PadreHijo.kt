package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun ComponentePadre(
    estaActivo : Boolean = false
){
    ComponenteHijo(estaActivo,{estaActivo!=estaActivo})
}

@Composable
fun ComponenteHijo(
    estado : Boolean,
    respuesta : () -> Unit
){
    var texto by remember {mutableStateOf(
        if(estado)
            "Activado"
        else
            "Desactivado")
    }

    Button(onClick = respuesta){
        Text(text="$texto")
    }
}