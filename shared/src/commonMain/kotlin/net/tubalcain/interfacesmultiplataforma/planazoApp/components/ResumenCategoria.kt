package net.tubalcain.interfacesmultiplataforma.planazoApp.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlexDirection.Companion.Row
import androidx.compose.foundation.layout.GridFlow.Companion.Row
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Tarjeta de resumen de una categoría de eventos.
 * Muestra el nombre de la categoría y la cantidad de eventos de esta.
 * El color del fondo de la tarjeta cambia dependiendo de si está seleccionada o no.
 *
 * @param categoria Nombre de la categoría.
 * @param cantidad Cantidad de eventos que son de una misma categoría.
 * @param seleccionada Detecta si la categoría está seleccionada o no.
 * @param onClick Acción asignada a la tarjeta cuando es pulsada.
 * @param modifier Modificador opcional de la tarjeta, tiene un valor por defecto.
 */

@Composable
fun ResumenCategoria(
    categoria : String,
    cantidad : Int,
    seleccionada : Boolean,
    onClick : () -> Unit,
    modifier : Modifier = Modifier
){
    //Si la tarjeta ha sido seleccionada, obtiene el color primario (morado oscuro)
    //Si no, es de color secundario (gris oscuro)
    val fondo = if(seleccionada) {
        MaterialTheme.colorScheme.primaryContainer
    }else {
        MaterialTheme.colorScheme.secondaryContainer
    }
    Card(
        modifier = modifier.clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = fondo
        )
    ){
        Column(
            modifier = Modifier.padding(10.dp)
        ){
            Row(){
                Text(
                    text = categoria,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
            Row(){
                Text(
                    text="Nº de eventos: $cantidad"
                )
            }
        }
    }
}