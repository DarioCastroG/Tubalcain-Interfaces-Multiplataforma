package net.tubalcain.interfacesmultiplataforma.planazoApp.logic

import net.tubalcain.interfacesmultiplataforma.planazoApp.model.Evento

/**
 * Función que cuenta la cantidad de eventos de una categoría seleccionada
 *
 * @param eventos Lista de eventos que se van a contar.
 * @param categoriaElegida Categoría de los eventos que hay que contar.
 *
 * @return Cantidad de eventos de la categoría elegida. Si la categoría es "Todos", devuelve todos los eventos de la lista.
 */
fun contarEventosPorCategoria(
    eventos : List<Evento>,
    categoriaElegida : String,
) : Int
{
    if(categoriaElegida == "Todos") {
        //Devuelve la cantidad total de eventos en la app
        return eventos.count();
    }else{
        //Devuelve la cantidad de eventos que tiene una categoría
        return eventos.filter { evento ->
            evento.categoria.contains(
                categoriaElegida
            )
        }.count()
    }
}