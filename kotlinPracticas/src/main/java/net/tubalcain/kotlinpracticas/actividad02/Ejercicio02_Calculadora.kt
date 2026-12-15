package net.tubalcain.kotlinpracticas.actividad02

fun sumar(
    sumandoUno : Double,
    sumandoDos : Double
) : Double {
    return sumandoUno+sumandoDos
}

fun restar(
    minuendo : Double,
    sustraendo : Double
) : Double {
    return minuendo-sustraendo
}

fun multiplicar(
    factorUno : Double,
    factorDos : Double
) : Double {
    return factorUno*factorDos
}

fun division(
    dividendo : Double,
    divisor : Double
) : Double? {
    if(divisor == 0.0){
        return null
    }else{
        return dividendo/divisor
    }
}