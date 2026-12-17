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

    //Ejercicio 2
    val numeroUno = 10.0
    val numeroDos = 4.0
    print("Número uno: $numeroUno y número 2: $numeroDos")
    //Operaciones de la calculadora:
    println("Suma de los dos números: "+sumar(numeroUno,numeroDos))
    println("Resta de los dos números: "+restar(numeroUno, numeroDos))
    println("Multiplicación de los dos números: "+multiplicar(numeroUno,numeroDos))
    println("División de los dos números: "+dividir(numeroUno,numeroDos))
    //Revisión de lo que pasa si no hay número
    val divisionEntreCero = if(dividir(numeroUno,0.0)!=null){
        dividir(numeroUno,0.0)
    }else{
        "Alerta: no se puede dividir entre 0.0 " +
                "\nResultado de la división sin ningún filtro: " +dividir(numeroUno,0.0)
    }
    println("División de un número entre 0: $divisionEntreCero")
    println("Resultado de la división sin ningún filtro: "+dividir(numeroUno,0.0))

    //Ejercicio 3
    val listaNotas = listOf(4.9, 5.0, 7.0, 9.0, 10.0, 11.0)
    for (nota in listaNotas){
        println("Nota: $nota | Calificación: "+clasificarNotas(nota)+
                " | ¿Está aprobada? "+if(estaAprobada(nota)){"Si"}else {"No"})
    }

    //Ejercicio 4
    //Lambda para revisar si un número es positivo
    val lambdaPositivos : (Int) -> Boolean = {numero ->
        numero > 0
    }
    //Lambda para revisar si un número es par
    val lambdaPares : (Int) -> Boolean = {numero ->
        numero%2 == 0
    }
    //Traigo la lista del ejercicio 4
    println("Lista de numeros: $listaNumeros")
    println("Cantidad de números positivos en la lista: "+analizarNumeros(listaNumeros,lambdaPositivos))
    println("Cantidad de números pares en la lista: "+analizarNumeros(listaNumeros,lambdaPares))

}