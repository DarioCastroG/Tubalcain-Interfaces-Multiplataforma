package net.tubalcain.interfacesmultiplataforma

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import net.tubalcain.interfacesmultiplataforma.planazoApp.screens.PlanazoApp
import net.tubalcain.interfacesmultiplataforma.planazoApp.screens.PlanazoAppTarea5

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "InterfacesMultiplataforma",
    ) {
        PlanazoAppTarea5()
    }
}