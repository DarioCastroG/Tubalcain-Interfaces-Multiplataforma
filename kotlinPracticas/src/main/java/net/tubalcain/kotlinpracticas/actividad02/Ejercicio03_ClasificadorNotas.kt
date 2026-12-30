package net.tubalcain.kotlinpracticas.actividad02

fun clasificarNotas(
    nota : Double
) : String {
    //Creo una variable para devolver el resultado de la nota
    var resultado = "Pendiente de clasificar"
    //Reviso el valor de la nota y su clasificación correspondiente
    resultado = when {
        0.0<= nota && nota < 5.0 -> "Suspenso"
        5.0<= nota && nota < 6.0 -> "Suficiente"
        6.0<= nota && nota < 7.0 -> "Bien"
        7.0<= nota && nota < 9.0-> "Notable"
        nota in 9.0..10.0 -> "Sobresaliente"
        //Si la nota no entra en ninguna de las categorías anteriores, no es válida
        else -> "Nota no válida"
    }
    return resultado
}

fun estaAprobada(
    nota : Double
) : Boolean
{
    //Con este valor reviso si la nota es válida y si no está suspensa
    val resultadoNota = clasificarNotas(nota)

    if(resultadoNota.equals("Nota no válida") || resultadoNota.equals("Suspenso")){
        //No está aprobada
        return false
    }else{
        //Está aprobada
        return true
    }
}

fun main(){
    val listaNotas = listOf(4.9, 5.0, 7.0, 9.0, 10.0, 11.0)
    for (nota in listaNotas){
        println("Nota: $nota | Calificación: "+clasificarNotas(nota)+
                " | ¿Está aprobada? "+if(estaAprobada(nota)){"Si"}else {"No"})
    }
}