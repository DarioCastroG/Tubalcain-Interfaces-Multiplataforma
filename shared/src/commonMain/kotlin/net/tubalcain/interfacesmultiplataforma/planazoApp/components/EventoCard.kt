package net.tubalcain.interfacesmultiplataforma.planazoApp.components


import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.tubalcain.interfacesmultiplataforma.planazoApp.model.Evento

@Composable
fun EventoCard(
    evento: Evento,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    mostrarDescripcion: Boolean = false,
    modoCompacto: Boolean = false,
    clickFavorito: () -> Unit,
    estadoFavorito: Boolean,
    colorFondo: Color = Color(0xFF252535),
    colorFavorito : Color = Color(0xFF3863FF),
    colorCategoria: Color = Color(0xFFB5A2FF)
) {

    val morado = MaterialTheme.colorScheme.primary

    //Añado el modificador animateContentSize para hacer el cambio de tamaño más natural
    Card(
        modifier = modifier
            .widthIn(max = 850.dp)
            .fillMaxWidth()
            .animateContentSize(),
        onClick = onClick,
            .clickable(
                onClickLabel = "Abrir detalles de ${evento.nombre}",
                onClick = onClick
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor =
                if(estadoFavorito)
                    colorFavorito
                else
                    colorFondo
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = evento.emoji,
                fontSize = 36.sp
                modifier = Modifier.clearAndSetSemantics {}
            )
            //Si está en modo compacto, el resto de parámetros permanecen ocultos
            AnimatedVisibility(
                visible = !modoCompacto,
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = evento.nombre,
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )


                    Text(
                        text = evento.categoria,
                        color = colorCategoria
                    )

                    Text(
                        text = evento.fecha,
                        color = Color.LightGray
                    )

                    AnimatedVisibility(
                        visible = mostrarDescripcion
                    ) {
                        Text(
                            text = evento.descripcion,
                            color = Color.LightGray,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }

            AnimatedVisibility(
                visible = modoCompacto,
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = evento.nombre,
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            BotonFavorito(
                onClick = clickFavorito,
                estrella =
                    if(estadoFavorito){
                        "★"
                    }else{
                        "☆"
                    }
            )

            Text(
                text = "›",
                color = morado,
                fontSize = 30.sp
            )
        }
    }
}
