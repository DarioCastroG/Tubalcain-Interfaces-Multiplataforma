package net.tubalcain.kotlinpracticas.actividad02

fun main(){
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
}