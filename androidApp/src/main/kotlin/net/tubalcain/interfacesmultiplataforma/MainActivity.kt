package net.tubalcain.interfacesmultiplataforma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import net.tubalcain.interfacesmultiplataforma.planazoApp.screens.PlanazoApp
<<<<<<< HEAD
import net.tubalcain.interfacesmultiplataforma.planazoApp.screens.PlanazoAppTarea5
=======
import net.tubalcain.interfacesmultiplataforma.planazoApp.screens.PlanazoAppTarea4
>>>>>>> Tarea4

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
<<<<<<< HEAD
            PlanazoAppTarea5()
=======
            PlanazoAppTarea4()
>>>>>>> Tarea4
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
//    RegisterScreen()
}

