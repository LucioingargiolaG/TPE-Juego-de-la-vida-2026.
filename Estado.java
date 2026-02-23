/*
 * Acá aplico el Patrón State para manejar el comportamiento de las celdas.
 * (si está viva, muerta o latente), la Celda le delega esa responsabilidad a su Estado.

 * 1. El Tablero cuenta los vecinos.
 * 2. El Tablero le pasa ese número a la Celda.
 * 3. La Celda le pasa el número a su Estado actual.
 * 4. El Estado aplica las reglas y le devuelve a la Celda el objeto con el Estado nuevo.
 */

public abstract class Estado {
    // Metodo que hace referencia si el estado suma como "vivo" a la hora de contar
    // los vecinos.
    public abstract boolean esConsideradaViva();

    // Me devuelve el caracter que tengo que imprimir en la consola (., O, X).
    public abstract char getSimbolo();

    // Recibe la cantidad de vecinos vivos y me devuelve el nuevo estado (el objeto)
    // que le va a tocar a la celda en el próximo turno.
    public abstract Estado calcularProximoEstado(int vecinosVivos);
}
