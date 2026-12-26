package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ComponentePrincipal(){
    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color(0x008080))
            .padding(24.dp)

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
            .background(Color(0xFF1976D2))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ){
        Text(text = "Cabecera del Composable",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold)
    }
}

@Composable
fun Contenido(){
    Row(modifier = Modifier.fillMaxWidth()
        .background(Color(0xFF008080))
        .padding(20.dp)
        .height(640.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically){
        Box(modifier = Modifier.padding(10.dp)
            .height(18.dp)
            .background(Color(0xFFFA5000)),){
            Text("Primer elemento creado.",
                fontWeight= FontWeight.Bold)
        }
        Box(modifier = Modifier.padding(10.dp)
            .height(18.dp)
            .background(Color(0xFFDC143C)),){
            Text("Aquí va el otro elemento.",
                fontWeight= FontWeight.Thin)
        }
    }
}

@Composable
fun Pie(){
    Box(modifier = Modifier.fillMaxWidth()
        .background(Color(0xFFC577FF))
        .padding(20.dp),
        contentAlignment = Alignment.BottomCenter){
        Text("Pie del Composable",
            fontSize = 18.sp,
            fontStyle = FontStyle.Italic)
    }
}