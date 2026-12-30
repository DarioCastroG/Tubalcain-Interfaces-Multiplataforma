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

fun main(){
    //Lambda para revisar si un número es positivo
    val lambdaPositivos : (Int) -> Boolean = {numero ->
        numero > 0
    }
    //Lambda para revisar si un número es par
    val lambdaPares : (Int) -> Boolean = {numero ->
        numero%2 == 0
    }
    println("Lista de numeros: $listaNumeros")
    println("Cantidad de números positivos en la lista: "+analizarNumeros(listaNumeros,lambdaPositivos))
    println("Cantidad de números pares en la lista: "+analizarNumeros(listaNumeros,lambdaPares))

}