# Trabajo Práctico Especial: El Juego de la Vida (2026)

## 📌 Instrucciones de Ejecución

1. Abrir una terminal o consola en el directorio del proyecto.
2. Compilar todos los archivos Java ejecutando: `javac *.java`
3. Ejecutar el programa principal con: `java Main`
4. Seguir las instrucciones en el menú interactivo (CLI) para cargar un tablero desde la carpeta `ejemplos/` o generar uno aleatorio.

## 🏗️ Diseño del Sistema y Arquitectura

El proyecto fue desarrollado aplicando los principios SOLID y una clara separación de responsabilidades:

- **Separación Modelo-Vista:** La lógica del juego (Modelo) está completamente aislada de la consola (Vista). La clase `Tablero` y las entidades biológicas no tienen interacción con `System.out`, dejando esa responsabilidad exclusivamente a la clase `Main`.
- **Cargador Externo:** La lectura de archivos `.txt` se delegó a la clase `CargadorTablero`, aislando el manejo de excepciones y lectura de buffers del motor lógico.
- **Patrón State y Polimorfismo:** El comportamiento de las celdas no se maneja con sentencias `if/else` o `switch` anidadas. La clase `Celda` delega la lógica de evolución a su `Estado` actual (`EstadoVivo`, `EstadoMuerto`, `EstadoLatente`, `EstadoEnfermo`).

## 🚀 Extensibilidad del Código

El diseño implementado permite agregar nuevas reglas y estados con un impacto mínimo en el código existente, respetando el principio Open/Closed.

**¿Cómo agregar un nuevo estado (ej. EstadoZombie)?**

1. Crear una clase `EstadoZombie` que herede de la clase abstracta `Estado`.
2. Implementar los métodos abstractos:
   - `esConsideradaViva()`: Retornar true o false según corresponda.
   - `getSimbolo()`: Retornar el carácter para la vista (ej. 'Z').
   - `calcularProximoEstado(int vecinos)`: Definir las reglas de supervivencia y retornar el nuevo objeto Estado.
3. Agregar la validación del nuevo carácter en `CargadorTablero` para inicializar el estado.
   _Nota: La clase `Celda` y la clase `Tablero` NO necesitan ser modificadas en absoluto para soportar este nuevo comportamiento._
