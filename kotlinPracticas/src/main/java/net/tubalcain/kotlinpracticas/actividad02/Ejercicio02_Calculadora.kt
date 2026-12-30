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

fun dividir(
    dividendo : Double,
    divisor : Double
) : Double? {
    if(divisor == 0.0){
        return null
    }else{
        return dividendo/divisor
    }
}

fun main(){
    val numeroUno = 10.0
    val numeroDos = 4.0
    print("Número uno: $numeroUno y número 2: $numeroDos")

    println("Suma de los dos números: "+sumar(numeroUno,numeroDos))
    println("Resta de los dos números: "+restar(numeroUno, numeroDos))
    println("Multiplicación de los dos números: "+multiplicar(numeroUno,numeroDos))
    println("División de los dos números: "+dividir(numeroUno,numeroDos))
    //Revisión de lo que pasa si el divisor es 0
    val divisionEntreCero = if(dividir(numeroUno,0.0)!=null){
        dividir(numeroUno,0.0)
    }else{
        "Alerta: no se puede dividir entre 0.0 " +
                "\nResultado de la división sin ningún filtro: " +dividir(numeroUno,0.0)
    }
    println("División de un número entre 0: $divisionEntreCero")
    println("Resultado de la división sin ningún filtro: "+dividir(numeroUno,0.0))
}