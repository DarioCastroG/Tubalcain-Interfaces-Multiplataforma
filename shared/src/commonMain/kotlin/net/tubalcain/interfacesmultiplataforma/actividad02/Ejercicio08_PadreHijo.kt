package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.runtime.Composable

@Composable
fun ComponentePadre(
    estaActivo : Boolean = false
){

}

@Composable
fun ComponenteHijo(
    estado : Boolean,
    respuesta : () -> Unit
){

}