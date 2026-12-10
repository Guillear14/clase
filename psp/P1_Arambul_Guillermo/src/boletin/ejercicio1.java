package boletin;

// Ejercicio 1: Contadores
// Tres hilos que cuentan del 1 al N, cada uno con su nombre.
public class ejercicio1 {

    // La clase implementa Runnable (no hereda de Thread, como pide el enunciado).
    static class Contador implements Runnable {
        private String nombre; // Nombre del contador, por ejemplo "Contador A"
        private int n;         // Número hasta el que debe contar

        // Constructor: recibe el nombre y el número N
        public Contador(String nombre, int n) {
            this.nombre = nombre;
            this.n = n;
        }

        // Código que se ejecuta dentro de cada hilo
        @Override
        public void run() {
            // Cuenta del 1 al N, ambos incluidos
            for (int i = 1; i <= n; i++) {
                System.out.println(nombre + ": " + i);
            }
        }
    }

    public static void main(String[] args) {
        // Creamos las tres tareas con sus nombres y sus valores de N
        Contador a = new Contador("Contador A", 5);
        Contador b = new Contador("Contador B", 10);
        Contador c = new Contador("Contador C", 15);

        // Cada Runnable necesita un Thread que lo ejecute
        Thread h1 = new Thread(a);
        Thread h2 = new Thread(b);
        Thread h3 = new Thread(c);

        // start() lanza los hilos para que corran a la vez
        h1.start();
        h2.start();
        h3.start();

        // Pista: prueba con N = 5000 o 10000 y observa qué hilo termina primero.
        // La salida se mezcla y el orden cambia de una ejecución a otra.
    }
}