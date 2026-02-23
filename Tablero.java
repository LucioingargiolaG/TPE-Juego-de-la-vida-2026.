public class Tablero {

    // Tamaños fijos del tablero por ahora (10x10)
    public static final int FILAS_DEFECTO = 10;
    public static final int COLUMNAS_DEFECTO = 10;

    // La matriz bidimensional que guarda todas mis celdas
    private Celda[][] grilla;

    // Constructor: prepara la mesa antes de empezar a jugar
    public Tablero() {
        // Creo la matriz con los tamaños que definí arriba
        this.grilla = new Celda[FILAS_DEFECTO][COLUMNAS_DEFECTO];

        // Recorro toda la matriz para llenarla
        for (int f = 0; f < FILAS_DEFECTO; f++) {
            for (int c = 0; c < COLUMNAS_DEFECTO; c++) {
                // Siento a una celda muerta en cada casillero para que no tire error
                grilla[f][c] = new Celda(new EstadoMuerto());
            }
        }
    }

    // Nuevo constructor que acepta el tamaño que le manda el CargadorTablero
    public Tablero(int filas, int columnas) {
        this.grilla = new Celda[filas][columnas];

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                grilla[f][c] = new Celda(new EstadoMuerto());
            }
        }
    }

    // --- MÉTODOS PARA LA VISTA (Para que el Main pueda dibujar) ---

    public int getFilas() {
        return this.grilla.length;
    }

    public int getColumnas() {
        return this.grilla[0].length;
    }

    public char getSimboloCelda(int f, int c) {
        return this.grilla[f][c].getSimbolo();
    }

    // El radar: me dice cuántas celdas vivas hay alrededor de una coordenada exacta
    public int contarVecinosVivos(int fila, int columna) {
        int vecinosVivos = 0;

        // Busco un casillero para atrás y uno para adelante (en las filas)
        for (int f = fila - 1; f <= fila + 1; f++) {

            // Lo mismo con las columnas
            for (int c = columna - 1; c <= columna + 1; c++) {

                // ACÁ ESTÁ EL ESCUDO CORREGIDO: Usamos getFilas() y getColumnas()
                if (f >= 0 && f < this.getFilas() && c >= 0 && c < this.getColumnas()) {

                    // Me aseguro de no contar a la celda central donde estoy parado
                    if (f != fila || c != columna) {

                        // Si la celda vecina suma como viva, le sumo 1 al contador
                        if (this.grilla[f][c].esConsideradaViva()) {
                            vecinosVivos++;
                        }
                    }
                }
            }
        }
        return vecinosVivos;
    }

    // Paso 1 del motor: le aviso a cada celda su futuro, pero sin cambiarla todavía
    public void planificarSiguienteTurno() {
        // ACÁ CORREGIMOS LOS LÍMITES
        for (int f = 0; f < this.getFilas(); f++) {
            for (int c = 0; c < this.getColumnas(); c++) {
                // Uso el radar para ver cuántos vecinos tiene esta celda
                int cantidadVecinos = this.contarVecinosVivos(f, c);
                // Le paso el número a la celda para que planee qué hacer
                this.grilla[f][c].calcularSiguienteTurno(cantidadVecinos);
            }
        }
    }

    // Paso 2 del motor: hago el cambio definitivo de todas las celdas a la vez
    public boolean actualizarEstadoTabla() {
        boolean cambioElTablero = false;

        // ACÁ CORREGIMOS LOS LÍMITES
        for (int f = 0; f < this.getFilas(); f++) {
            for (int c = 0; c < this.getColumnas(); c++) {

                // Le pregunto a la celda si cambió. Si me dice que sí, levanto la bandera
                boolean celdaCambio = this.grilla[f][c].actualizarEstado();

                if (celdaCambio == true) {
                    cambioElTablero = true;
                }
            }
        }

        // Si al menos UNA celda me devolvió true, esto retorna true.
        // Si todas me devolvieron false, esto retorna false y el juego sabe que tiene
        // que cortar.
        return cambioElTablero;
    }

    // Método para cambiar el estado de una celda específica desde el Main
    public void setEstadoCelda(int f, int c, Estado nuevoEstado) {
        this.grilla[f][c] = new Celda(nuevoEstado);
    }
}