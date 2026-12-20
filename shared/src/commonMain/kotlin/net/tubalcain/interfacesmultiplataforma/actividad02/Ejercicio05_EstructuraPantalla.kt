package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun ComponentePrincipal(){
    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color(0x008080))

    ){
        Cabecera()

        Contenido()

        Pie()
    }
}

@Composable
fun Cabecera(){
    Box(
        modifier = Modifier.fillMaxWidth()
            .background(Color(0xFF1976D2)),

    ){
        Text(text = "Cabecera del Composable",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold)
    }
}

@Composable
fun Contenido(){
    Row(){
        Box(){
            Text("Primer elemento creado.")
        }
        Box(){
            Text("Aquí va el otro elemento.")
        }
    }
}

@Composable
fun Pie(){
    Box(){
        Text("Pie del Composable")
    }
}