package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun ComponentePadre() {
    var estaActivo by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Text(
            if (estaActivo)
                "Opción activada"
            else
                "Opción desactivada"
        )

        ComponenteHijo(estaActivo, { estaActivo = !estaActivo })

    }
}

@Composable
fun ComponenteHijo(
    estado : Boolean,
    respuesta : () -> Unit
){
    Button(onClick = respuesta){
        Text(if(estado)
                "Pulsar para desactivar la opción"
            else
                "Pulsar para activar la opción")
    }
}