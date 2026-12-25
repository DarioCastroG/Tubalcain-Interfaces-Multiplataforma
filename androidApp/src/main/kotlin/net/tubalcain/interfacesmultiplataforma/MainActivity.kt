package net.tubalcain.interfacesmultiplataforma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
<<<<<<< HEAD
import net.tubalcain.interfacesmultiplataforma.actividad02.ComponentePadre
import net.tubalcain.interfacesmultiplataforma.actividad02.Contador

//import net.tubalcain.interfacesmultiplataforma.planazoApp.screens.PlanazoApp

=======
import net.tubalcain.interfacesmultiplataforma.actividad04.ChristmasFest
>>>>>>> b2245bcde8f0c370957c00120f189be539e663f5

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
<<<<<<< HEAD
            ComponentePadre()
=======
            ChristmasFest()
>>>>>>> b2245bcde8f0c370957c00120f189be539e663f5
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    Contador()
}

