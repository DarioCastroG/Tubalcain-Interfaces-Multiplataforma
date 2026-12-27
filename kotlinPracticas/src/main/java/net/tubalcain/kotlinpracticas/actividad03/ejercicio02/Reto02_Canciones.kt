package net.tubalcain.kotlinpracticas.actividad03.ejercicio02

data class Cancion(
    val titulo: String,
    val segundos: Int,
    val favorita: Boolean
)

fun main() {
    val canciones = listOf(
        Cancion("Aurora", 180, true),
        Cancion("Bruma", 240, false),
        Cancion("Norte", 120, true),
        Cancion("Eco", 210, false)
    )

    // Desarrolla aquí el ejercicio.

    //Lista original:
    println("Lista: $canciones")

    //Selección de canciones de más de 200 segundos
    val seleccion = canciones.filter { cancion -> cancion.segundos > 200}
    println("Canciones con más de 200s: $seleccion")
    //Transformación
    val transformacion = canciones.map { cancion -> cancion.titulo}
    println("Títulos de las canciones: $transformacion")
    //Buscar en la lista una canción llamada "Luz"
    val busqueda = canciones.filter{cancion -> cancion.titulo == "Luz"}

    //Si no hay nada dentro de la búsqueda, devuelve que no se encontró
    val resultado = if(busqueda.size<1){
        "No encontrada"
    }else{
        busqueda
    }

    println("Canción que se llame 'Luz': $resultado")
}