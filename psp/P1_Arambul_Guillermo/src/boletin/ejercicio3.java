package boletin;

import java.util.Random;

// Ejercicio 3: Carrera de caballos
// Cada caballo es un hilo que avanza a saltos aleatorios hasta llegar a 100 metros.
class Caballo extends Thread {
    private int idCaballo; // Dorsal del caballo (del 1 al 5)

    public Caballo(int id) {
        this.idCaballo = id;
    }

    @Override
    public void run() {
        int distancia = 0;       // Metros recorridos, empieza en 0
        Random rand = new Random(); // Generador de números aleatorios

        // Sigue corriendo mientras no llegue a la meta
        while (distancia < 100) {
            // Paso 1: avanza entre 1 y 10 metros
            distancia += rand.nextInt(10) + 1;

            // Paso 3: muestra su posición tras el paso
            System.out.println("Caballo " + idCaballo + ": " + distancia + " metros");

            // Paso 4: si llega o supera los 100 metros, avisa y termina
            if (distancia >= 100) {
                System.out.println("¡El caballo " + idCaballo + " ha llegado a la meta!");
                break;
            }

            // Paso 2: duerme entre 100 y 500 ms antes del siguiente paso
            try {
                Thread.sleep(rand.nextInt(401) + 100);
            } catch (InterruptedException e) {
                System.out.println("Caballo " + idCaballo + " interrumpido.");
            }
        }
    }
}

public class ejercicio3 {
    public static void main(String[] args) {
        // Array donde guardamos los 5 caballos
        Caballo[] caballos = new Caballo[5];

        // Creamos cada caballo con un bucle y lo arrancamos
        for (int i = 0; i < 5; i++) {
            caballos[i] = new Caballo(i + 1); // Dorsales del 1 al 5
            caballos[i].start();
        }

        // Pregunta: ¿gana siempre el mismo caballo?
        // Respuesta: no. Cada paso y cada pausa son aleatorios, así que el ganador
        // depende del azar, no del orden en que se crean los hilos.
    }
}