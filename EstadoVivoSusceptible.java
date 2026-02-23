public class EstadoVivoSusceptible extends EstadoVivo {

    // Modifica la regla original para agregar la probabilidad de enfermedad.
    @Override
    public Estado calcularProximoEstado(int vecinos) {

        // Calcula un número al azar. Si entra en el 25% de probabilidad, retorna un
        // nuevo EstadoEnfermo.
        if (Math.random() < 0.25) {
            return new EstadoEnfermo();
        }

        // Si no entró en ese 25%, llama al método original de la clase padre
        // (EstadoVivo) para usar su lógica.
        return super.calcularProximoEstado(vecinos);
    }
}