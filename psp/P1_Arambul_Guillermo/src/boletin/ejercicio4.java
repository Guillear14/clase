package boletin;

// Ejercicio 4: Tablas de multiplicar
// Diez hilos, cada uno escribe la tabla de un número del 1 al 10.
public class ejercicio4 {

    static class TablaDeMultiplicar extends Thread {
        private int numero; // Número cuya tabla calcula este hilo

        public TablaDeMultiplicar(int numero) {
            this.numero = numero;
        }

        @Override
        public void run() {
            // Multiplica del 1 al 10
            for (int i = 1; i <= 10; i++) {
                int resultado = numero * i;
                System.out.println("numero: " + numero + " multiplicado por: " + i
                        + " da como resultado: " + resultado);
            }
        }
    }

    public static void main(String[] args) {
        // Array para guardar los 10 hilos
        TablaDeMultiplicar[] tablas = new TablaDeMultiplicar[10];

        // Creamos los hilos con un bucle (tabla del 1 al 10)
        for (int i = 0; i < 10; i++) {
            tablas[i] = new TablaDeMultiplicar(i + 1);
        }

        // Lanzamos todos los hilos a la vez
        for (TablaDeMultiplicar t : tablas) {
            t.start();
        }

        // Pregunta: ¿cómo queda la salida?
        // Respuesta: las líneas de las distintas tablas aparecen mezcladas y en un
        // orden distinto en cada ejecución, porque los hilos avanzan a su ritmo.
        // Dentro de una misma tabla sí se mantiene el orden 1, 2, 3... 10.
    }
}