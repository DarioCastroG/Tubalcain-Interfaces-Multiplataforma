Problemas:

1. Se puede introducir números negativos en la compra de entradas y comprar entradas con valor negativo.
- Lo solucionaría actualizando el filtro en estado a que te de el Error 001 si tienes 0 entradas o menos.
2. Cuando compras 0 entradas, sale el Error 001 sin una explicación de que es el error exactamente.
- Añadiría una explicación al Error 001 ("No puedes comprar una cantidad negativa o nula de entradas").
3. Si intentas reservar con el campo de cantidad de entradas vacío, salta el Error 001 .
- Modificaría el mensaje de Error 001 para añadir esta excepción.
4. Puedes reservar una entrada con un nombre vacío.
- Añadiría una advertencia en caso de que al hacer "trim" con el nombre, necesite escribir al menos 2 caracteres (Error 002. Debe escribir un nombre con al menos 2 letras).
5. Puedes reservar una entrada con un nombre de una sola letra.
- Aplico la misma solución que en el problema 4.
6. No hay un límite de entradas que puedes comprar, lo que sería irreal.
- Añadiría un error de escasez de existencias (Error 004. No se pueden comprar más de 6 entradas).
7. Aunque salga el Error 001, se siguen guardando los datos erróneos.
- Cambiaría el código para que si salta algún error, no se reserven las entradas y no aparezca la luz verde.
8. Al reservar una entrada correctamente, el indicador de esta es poco claro y difícil de ver (solo es un punto verde)
- Modifico estado para que muestre un texto sobre la reserva y convierto el texto en verde si es así