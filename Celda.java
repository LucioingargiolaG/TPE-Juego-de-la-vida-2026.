public class Celda {
    // variables para manejar turnos
    private Estado estadoActual;
    private Estado estadoFuturo;

    // Inicializa la celda con el estado que le asigne el tablero
    public Celda(Estado estadoActual) {
        this.estadoActual = estadoActual;
    }

    // --- METODOS DE DELEGACION ---
    // La celda no procesa la logica, le delega la respuesta a su estado actual.

    public boolean esConsideradaViva() {
        /*
         * La Celda está llamando a un método que se llama igual, pero que le pertenece
         * a otro objeto (al estadoActual).
         */
        return this.estadoActual.esConsideradaViva();
    }

    public char getSimbolo() {
        return this.estadoActual.getSimbolo();
    }

    // --- MÉTODOS DEL MOTOR DEL JUEGO ---

    // Calcula el próximo estado basándose en los vecinos y lo deja en espera.
    public void calcularSiguienteTurno(int vecinosVivos) {
        this.estadoFuturo = this.estadoActual.calcularProximoEstado(vecinosVivos);
    }

    // Compara si el estado cambiará en la próxima generación.
    // Sirve para que el Tablero sepa si el juego se estabilizó (si debe cortar el
    // ciclo).
    public boolean vaACambiarDeEstado() {
        return this.estadoActual.esConsideradaViva() != this.estadoFuturo.esConsideradaViva();
    }

    // Ahora devuelve true si hubo un cambio real, false si el estado quedó igual
    public boolean actualizarEstado() {
        boolean huboCambio = false;

        // Si el estado que calculó para el futuro NO ES el mismo que tiene ahora...
        if (this.estadoActual != this.estadoFuturo) {
            huboCambio = true;
        }

        // Aplico el cambio definitivo
        this.estadoActual = this.estadoFuturo;

        return huboCambio;
    }

}
