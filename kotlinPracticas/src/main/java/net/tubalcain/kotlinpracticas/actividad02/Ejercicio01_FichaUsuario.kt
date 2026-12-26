package net.tubalcain.kotlinpracticas.actividad02

data class Usuario(
    val nombre : String,
    val edad : Int,
    val alturaMetros : Double,
    val estudiaProgramacion : Boolean,
)

fun main(){
    //Ejercicio 1

    //Variables declaradas con tipos y valores definidos
    val nombre : String = "Ernesto"
    val edad : Int = 20
    val alturaMetros : Double = 1.67
    val estudiaProgramacion : Boolean = true

    println("$nombre | $edad | $alturaMetros | $estudiaProgramacion")

    //Cualidades de var y val :
    //val: no se puede modificar su valor una vez declarado
    //var: su valor puede ser modificado
    val numeroSinCambios = 4
    println("$numeroSinCambios")
    //Si intentas asignarle otro valor a un val, te dará error
    //numeroSinCambios += 3;
    var numeroMutable = 0
    println("$numeroMutable")
    numeroMutable += 10
    println("$numeroMutable")
    numeroMutable += 5
    println("$numeroMutable")

    val usuarioUno = Usuario(nombre,edad,alturaMetros,estudiaProgramacion)
    println(usuarioUno)
    val usuarioDos = usuarioUno.copy(nombre = "Ernesto", alturaMetros = 1.81)
    println(usuarioDos)

    println("¿Son los dos usuarios iguales?: "+(usuarioUno==usuarioDos))

}