public class EstadoMuerto extends Estado {

    // Retorna false porque está muerta.
    @Override
    public boolean esConsideradaViva() {
        return false;
    }

    // Retorna el caracter '.' para mostrar un espacio vacío en la matriz.
    @Override
    public char getSimbolo() {
        return '.';
    }

    // Si tiene exactamente 3 vecinos vivos, retorna un nuevo EstadoVivo.
    // Caso contrario, retorna 'this' para seguir muerta.
    @Override
    public Estado calcularProximoEstado(int vecinos) {
        if (vecinos == 3) {
            return new EstadoVivo();
        }
        return this;
    }
}
