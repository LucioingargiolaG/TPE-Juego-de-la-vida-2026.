public class EstadoLatente extends Estado {

    // Retorna false porque este estado no debe sumar como vecina viva.
    @Override
    public boolean esConsideradaViva() {
        return false;
    }

    // Retorna el caracter 'X' para representarse en la matriz.
    @Override
    public char getSimbolo() {
        return 'X';
    }

    // Si tiene exactamente 1 vecino vivo, retorna un nuevo EstadoVivo.
    // Si tiene otra cantidad, retorna 'this' para mantener su estado actual.
    public Estado calcularProximoEstado(int vecinos) {
        if (vecinos == 1) {
            return new EstadoVivo();
        }
        return this;
    }
}
