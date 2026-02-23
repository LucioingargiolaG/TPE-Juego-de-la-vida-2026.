public class EstadoVivo extends Estado {

    @Override
    public boolean esConsideradaViva() {
        // Una celda viva suma al contador de vecinos
        return true;
    }

    @Override
    public char getSimbolo() {
        // Símbolo para vivo según el enunciado
        return 'O';
    }

    @Override
    public Estado calcularProximoEstado(int vecinos) {
        // Muere por falta o exceso de vecinos
        if (vecinos < 2 || vecinos > 3) {
            return new EstadoMuerto();
        }
        // Si tiene 2 o 3 vecinos, sobrevive sin cambios
        return this;
    }

}
