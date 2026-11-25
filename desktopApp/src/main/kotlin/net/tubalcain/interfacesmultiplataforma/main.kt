package net.tubalcain.interfacesmultiplataforma

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import net.tubalcain.interfacesmultiplataforma.planazoApp.screens.PlanazoApp

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "InterfacesMultiplataforma",
    ) {
<<<<<<< HEAD
       PlanazoAppTarea()
=======
        PlanazoApp()
>>>>>>> 5086186192c13de07cc3aead4e4156966fc91199
    }
}