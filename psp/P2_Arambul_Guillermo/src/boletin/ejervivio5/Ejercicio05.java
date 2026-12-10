// Carpeta donde se guarda este archivo
package boletin.ejervivio5;

// Trae una herramienta para generar números al azar de forma rápida entre hilos
import java.util.concurrent.ThreadLocalRandom;

// Clase principal que simula una carrera entre 5 caracoles
public class Ejercicio05 {

    // Molde para crear a un caracol que compite corriendo por su cuenta
    static class Caracol extends Thread {
        // La distancia final donde está la meta (100 metros)
        private static final int META = 100;
        // Cajita para medir los metros que lleva recorridos el caracol, empezando en 0
        private int distanciaRecorrida = 0;
        // Cajita para guardar el instante exacto del reloj cuando cruza la meta
        private long tiempoLlegada;

        // Instrucciones para preparar al caracol asignándole su nombre
        public Caracol(String nombre) {
            // Le pasa el nombre al molde básico de Thread de Java
            super(nombre);
        // Fin de la preparación
        }

        // Entrega la hora exacta del reloj cuando el caracol llegó a la meta
        public long getTiempoLlegada() {
            // Devuelve el momento de llegada guardado
            return tiempoLlegada;
        // Fin del método getTiempoLlegada
        }

        // Avisa que aquí viene la carrera que corre el caracol
        @Override
        // Tarea que realiza el caracol durante la carrera
        public void run() {
            // Mientras el caracol no haya alcanzado los 100 metros de la meta sigue avanzando
            while (distanciaRecorrida < META) {
                // Intenta descansar un ratito
                try {
                    // El caracol se para a descansar durante 100 milisegundos
                    Thread.sleep(100);
                // Por si alguien lo interrumpe mientras descansa
                } catch (InterruptedException e) {
                    // Marca que ha sido interrumpido para enterarse
                    Thread.currentThread().interrupt();
                    // Se retira de la carrera de inmediato
                    return;
                // Fin del bloque de descanso
                }

                // Avance aleatorio entre 1 y 10 metros (ambos inclusive)
                int avance = ThreadLocalRandom.current().nextInt(1, 11);
                // Suma el avance pero sin pasarse nunca de los 100 metros de la meta
                distanciaRecorrida = Math.min(distanciaRecorrida + avance, META);

                // Muestra en la pantalla cuántos metros lleva recorridos este caracol
                System.out.println(getName() + " ha recorrido " + distanciaRecorrida + " m");
            // Fin de una vuelta del bucle de avance
            }

            // Requisito 1 y 4: guarda el instante de llegada sin imprimir tiempos
            tiempoLlegada = System.currentTimeMillis();
            // Muestra en pantalla el cartel de que este caracol acaba de cruzar la meta
            System.out.println(">>> " + getName() + " ha cruzado la meta!");
        // Fin de la carrera del caracol
        }
    // Fin del molde Caracol
    }

    // Botón de encendido del programa
    public static void main(String[] args) throws InterruptedException {
        // Número total de caracoles que van a competir (5 caracoles)
        final int NUM_CARACOLES = 5;
        // Prepara la fila o pista donde colocar a los 5 caracoles
        Caracol[] caracoles = new Caracol[NUM_CARACOLES];

        // Inicialización del array
        for (int i = 0; i < NUM_CARACOLES; i++) {
            // Crea cada caracol con su nombre "Caracol 1", "Caracol 2", etc.
            caracoles[i] = new Caracol("Caracol " + (i + 1));
        // Fin del bucle de preparación
        }

        // Muestra en pantalla el cartel de inicio de la carrera
        System.out.println("=== ¡COMIENZA LA CARRERA! ===\n");
        // Guarda la hora exacta del cronómetro justo antes de arrancar
        long inicio = System.currentTimeMillis();

        // Requisito 2: arrancar todos los hilos mediante un bucle
        for (Caracol c : caracoles) {
            // Da la orden de salida a cada caracol para empezar a correr a la vez
            c.start();
        // Fin de la orden de salida
        }

        // Requisito 2: esperar a que todos terminen mediante otro bucle
        for (Caracol c : caracoles) {
            // El árbitro espera a que cada caracol cruce la meta
            c.join();
        // Fin de la espera de caracoles
        }

        // Requisito 3: el hilo principal calcula y muestra los tiempos tras los join()
        System.out.println("\n=== RESULTADOS DE LA CARRERA ===");
        // Recorre todos los caracoles para ver el tiempo de cada uno
        for (Caracol c : caracoles) {
            // Calcula cuántos milisegundos tardó restando la hora de llegada menos la de inicio
            long duracion = c.getTiempoLlegada() - inicio;
            // Muestra en la pantalla el nombre del caracol y su tiempo total en milisegundos
            System.out.println(c.getName() + " tardó: " + duracion + " ms");
        // Fin del recuento de resultados
        }
    // Fin del método principal
    }
// Fin de la clase Ejercicio05
}
