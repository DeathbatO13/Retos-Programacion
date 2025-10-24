/**
 * @author Daniel Torres
 */

object Ejercicio06 {
    fun numRecursivo(numero: Int) {
        // Caso base: cuando el número llega a 0, se detiene la recursión.
        if (numero < 0) {
            return
        } else {
            // Imprime por consola el número actual
            println(numero)
            // Llama recursivamente a la función con el número decrecido en 1
            numRecursivo(numero - 1)
        }
    }

    @JvmStatic
    fun main(args: Array<String>) {
        // Llamada inicial a la función con el número inicial 100
        numRecursivo(100)
    }
}