public class EstadoEnfermo extends Estado {

    // Retorna siempre un nuevo EstadoMuerto para el próximo turno, sin importar la
    // cantidad de vecinos.
    @Override
    public Estado calcularProximoEstado(int vecinosVivos) {
        return new EstadoMuerto();
    }

    // Retorna true porque, aunque esté enferma, debe seguir sumando como vecina
    // viva.
    @Override
    public boolean esConsideradaViva() {
        return true;
    }

    // Retorna el caracter 'E' para representarse en la matriz.
    @Override
    public char getSimbolo() {
        return 'E';
    }
}