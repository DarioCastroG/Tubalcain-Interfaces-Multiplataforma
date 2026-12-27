# Reto 1:
- Uso de la función revisarCiudad():
  Se espera que esta función devuelva la misma cadena pasada
  a mayúsculas si no es nula. En caso de recibir null, devuelve
  la cadena "Sin ciudad"
  - Caso 1. revisarCiudad("Tarazona")
<<<<<<< HEAD
    - Resultado esperado: "TARAZONA"
    - Resultado real: "TARAZONA"
    - Al introducir un String la función crea una cadena a partir de esa 
     conviertiendola completamente a mayúsculas y la devulve como un String
     puro (no nulable).

  - Caso 2. revisarCiudad(null)
    - Resultado esperado: null
    - Resultado real: "Sin ciudad"
    - La función solo puede devolver valores de tipo String, lo que impide devolver
    null. Por eso, antes de enviar nada, se comprueba que si el parámetro pasado es
    nulo, devuelva el String "Sin ciudad".

# Reto 2:
- Caso 1: Selección -> val seleccion = canciones.filter{cancion -> cancion.segundos > 200}
  - Resultado esperado: seleccion = [Cancion("Bruma",240,false),Cancion("Eco",210,false)]
  - Resultado real: seleccion = [Cancion(nombre="Bruma",segundos=240,favorita=false),Cancion(nombre="Eco",segundos=210,favorita=false)]
  - La función filter filtra los elementos de la lista que cumplan las condiciones indicadas,
    en este caso, que la canción tenga más de 200 segundos. Al guardar una lista con objetos
    de una clase, se mostrarán por defecto cada atributo del objeto, diciendo su nombre y su valor.

- Caso 2: Transformación -> val transformacion = canciones.map{cancion -> cancion.titulo}
  - Resultado esperado: transformacion = ["Aurora","Bruma","Norte","Eco"]
  - Resultado real: transformacion = ["Aurora","Bruma","Norte","Eco"]
  - Al solo construir una lista nueva a partir de un único atributo de clase String,
    no es necesario construir un objeto nuevo, obteniendo un List<String> de un List<Cancion>

- Caso 3: Búsqueda -> val busqueda = canciones.filter{cancion -> cancion.titulo == "Luz"}, 
  val resultado = if (busqued.size<1) { busqueda }else{ "No encontrada" }
  - Resultado esperado: resultado = busqueda = []
  - Resultado real: resultado = "No encontrada"
  - Dentro de la lista no había ningún elemento que tuviera de nombre Luz, por lo que en vez de
  asignar una lista vacía, convierte el resultado en un String que le indica al usuario que no se
  encontró la canción.
=======
  - Caso 2. revisarCiudad(null)
# Reto 2:
>>>>>>> 746ed34a40ed63b4b5fa0af95439b020591dc81c
