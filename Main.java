import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
        try {
            // PASO 1: Preparamos el lector con buffer (tu estructura original)
            BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
            Tablero miTablero = null;

            System.out.println("--- BIENVENIDO AL JUEGO DE LA VIDA ---");

            // --- NUEVO: Menú para cumplir el punto de carga aleatoria ---
            System.out.println("¿Cómo querés empezar?");
            System.out.println("1. Cargar desde archivo .txt");
            System.out.println("2. Generar tablero al azar");
            System.out.print("Opción: ");
            int opcion = Integer.parseInt(teclado.readLine());

            if (opcion == 1) {
                // Lógica de archivo (tu paso 2 y 3 original)
                System.out.print("Ingresá la ruta del archivo (ej: ejemplos/semilla.txt): ");
                String rutaArchivo = teclado.readLine();

                CargadorTablero cargador = new CargadorTablero();
                miTablero = cargador.cargarDesdeArchivo(rutaArchivo);
            } else {
                // Lógica aleatoria (nueva pero con tu estructura de buffer)
                System.out.print("Ingresá cantidad de filas: ");
                int filas = Integer.parseInt(teclado.readLine());
                System.out.print("Ingresá cantidad de columnas: ");
                int columnas = Integer.parseInt(teclado.readLine());

                miTablero = new Tablero(filas, columnas);
                inicializarAleatorio(miTablero);
                System.out.println("¡Tablero generado aleatoriamente!");
            }

            // Control de seguridad
            if (miTablero == null) {
                System.out.println("No se pudo armar el tablero. Revisá el archivo y volvé a intentar.");
                return;
            }

            // PASO 4: Datos de la simulación (tu estructura original)
            System.out.print("¿Cuántas generaciones querés simular? (0 para infinito): ");
            int generacionesMaximas = Integer.parseInt(teclado.readLine());

            System.out.print("¿Cuántos milisegundos de pausa entre turnos? (ej: 500): ");
            int pausa = Integer.parseInt(teclado.readLine());

            System.out.println("\n¡Arranca la simulación!");
            int turnoActual = 0;

            while (generacionesMaximas == 0 || turnoActual < generacionesMaximas) {
                System.out.println("Generación: " + turnoActual);

                // Dibujado del tablero
                for (int f = 0; f < miTablero.getFilas(); f++) {
                    for (int c = 0; c < miTablero.getColumnas(); c++) {
                        System.out.print(miTablero.getSimboloCelda(f, c) + " ");
                    }
                    System.out.println();
                }

                System.out.println("---------------------");

                miTablero.planificarSiguienteTurno();
                boolean huboCambios = miTablero.actualizarEstadoTabla();

                if (huboCambios == false) {
                    System.out.println("El universo se quedó quieto. Fin del juego.");
                    break;
                }

                Thread.sleep(pausa);
                turnoActual++;
            }

            System.out.println("Simulación terminada.");

        } catch (Exception e) {
            System.out.println("Hubo un error al ingresar los datos: " + e.getMessage());
        }
    }

    // Método simple para el llenado aleatorio sin agregar clases nuevas
    private static void inicializarAleatorio(Tablero t) {
        for (int f = 0; f < t.getFilas(); f++) {
            for (int c = 0; c < t.getColumnas(); c++) {
                // 30% de probabilidad de que la celda nazca viva
                if (Math.random() < 0.3) {
                    t.setEstadoCelda(f, c, new EstadoVivoSusceptible());
                } else {
                    t.setEstadoCelda(f, c, new EstadoMuerto());
                }
            }
        }
    }
}