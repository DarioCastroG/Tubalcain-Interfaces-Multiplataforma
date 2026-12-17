package net.tubalcain.kotlinpracticas.actividad02

val listaNumeros = listOf(3, -4, 0, 5, -1, 6, 2, -3)

fun analizarNumeros(
    lista : List<Int>,
    lambda : (Int) -> Boolean
) : Int {
    //Calcula cuántos números cumplen la función del lambda dado (si devuleven true)
    var numerosValidos = 0
    for (numero in lista){
        if(lambda(numero)){
            numerosValidos++
        }
    }
    return numerosValidos
}