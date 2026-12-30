package net.tubalcain.kotlinpracticas.actividad03.ejercicio01

fun main() {
    // Desarrolla aquí las pruebas del ejercicio.
    val ciudadUno = revisarCiudad("Tarazona")
    val ciudadDos = revisarCiudad(null)

    println("Ciudad 1: $ciudadUno")
    println("Ciudad 2: $ciudadDos")
}

fun revisarCiudad(
    ciudad : String?
) : String {
    var nombreCiudad = if(ciudad!=null){
        ciudad.uppercase()
    }else{
        "Sin ciudad"
    }

    return nombreCiudad
}