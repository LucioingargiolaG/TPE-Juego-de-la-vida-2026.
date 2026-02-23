import java.io.BufferedReader;
import java.io.FileReader;

public class CargadorTablero {

    public Tablero cargarDesdeArchivo(String rutaArchivo) {
        Tablero tablero = null;

        try {
            // Preparamos el lector clásico que usabas en Prog 1
            BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo));

            // Leemos la primera línea (ej: "5 5")
            String primeraLinea = lector.readLine();

            if (primeraLinea != null) {
                // Partimos la línea por el espacio para sacar los números
                String[] dimensiones = primeraLinea.split(" ");
                int filas = Integer.parseInt(dimensiones[0]);
                int columnas = Integer.parseInt(dimensiones[1]);

                // Instanciamos el tablero con el tamaño exacto que pide el archivo
                tablero = new Tablero(filas, columnas);

                // Leemos el resto del archivo, fila por fila
                for (int f = 0; f < filas; f++) {
                    String linea = lector.readLine();

                    if (linea != null) {
                        for (int c = 0; c < columnas; c++) {
                            char simbolo = linea.charAt(c);

                            // Asignamos el estado dependiendo del caracter
                            if (simbolo == 'O' || simbolo == 'o') {
                                // Usamos la versión susceptible para que pueda enfermarse sola
                                tablero.setEstadoCelda(f, c, new EstadoVivoSusceptible());
                            } else if (simbolo == 'X' || simbolo == 'x') {
                                tablero.setEstadoCelda(f, c, new EstadoLatente());
                            } else if (simbolo == 'E' || simbolo == 'e') {
                                tablero.setEstadoCelda(f, c, new EstadoEnfermo());
                            } else {
                                // Cualquier otro caracter (como el '.') será una celda muerta
                                tablero.setEstadoCelda(f, c, new EstadoMuerto());
                            }
                        }
                    }
                }
            }

            lector.close(); // Cerramos el archivo

        } catch (Exception e) {
            System.out.println("Ocurrió un error al leer el archivo: " + e.getMessage());
        }

        return tablero;
    }
}
