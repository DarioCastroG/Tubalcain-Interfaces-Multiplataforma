package net.tubalcain.interfacesmultiplataforma.actividad02

<<<<<<< HEAD
import androidx.compose.foundation.layout.Column
=======
>>>>>>> ee13b4b37a87d23525bddf612ec334d16378333f
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
<<<<<<< HEAD
fun ComponentePadre(){
    var estaActivo by remember{mutableStateOf(false)}
    Column(){
        Text(if(estaActivo)
                "Opción activada"
            else
                "Opción desactivada")

        ComponenteHijo(estaActivo, {estaActivo=!estaActivo})

    }
=======
fun ComponentePadre(
    estaActivo : Boolean = false
){
    ComponenteHijo(estaActivo,{estaActivo!=estaActivo})
>>>>>>> ee13b4b37a87d23525bddf612ec334d16378333f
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
<<<<<<< HEAD
        Text(if(estado)
                "Pulsar para desactivar la opción"
            else
                "Pulsar para activar la opción")
=======
        Text(text="$texto")
>>>>>>> ee13b4b37a87d23525bddf612ec334d16378333f
    }
}