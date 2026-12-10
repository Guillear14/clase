package boletin;

// Ejercicio 2: Procesamiento de datos por partes
// Cuatro hilos suman, cada uno, una cuarta parte de un array de 100 números.
public class Ejercicio02 {

    // Hilo que suma las posiciones de [inicio, fin] del array compartido
    static class SumaParcial extends Thread {
        private int[] array;    // Array compartido: todos los hilos trabajan sobre el mismo
        private int inicio;     // Primera posición que le toca (incluida)
        private int fin;        // Última posición que le toca (incluida)
        private int resultado;  // Suma parcial que guarda este hilo

        public SumaParcial(int[] array, int inicio, int fin) {
            this.array = array;
            this.inicio = inicio;
            this.fin = fin;
        }

        @Override
        public void run() {
            // Requisito 1: el hilo guarda su suma parcial en su atributo resultado
            resultado = 0;
            for (int i = inicio; i <= fin; i++) {
                resultado += array[i];
            }
        }

        // Permite al hilo principal leer la suma parcial después del join()
        public int getResultado() {
            return resultado;
        }
    }

    public static void main(String[] args) {
        // Array de 100 números enteros: en cada posición i guardamos el valor i
        int[] numeros = new int[100];
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = i;
        }

        // Creamos los cuatro hilos. Cada uno recibe el MISMO array y su rango:
        // hilo 0 -> 0..24, hilo 1 -> 25..49, hilo 2 -> 50..74, hilo 3 -> 75..99
        SumaParcial[] hilos = new SumaParcial[4];
        for (int k = 0; k < 4; k++) {
            int inicio = k * 25;
            int fin = inicio + 24;
            hilos[k] = new SumaParcial(numeros, inicio, fin);
        }

        // Arrancamos los cuatro hilos
        for (SumaParcial h : hilos) {
            h.start();
        }

        // Requisito 2: el hilo principal espera a los cuatro con join()
        try {
            for (SumaParcial h : hilos) {
                h.join();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Requisito 3: sumamos los cuatro resultados parciales
        int total = 0;
        for (int k = 0; k < 4; k++) {
            System.out.println("Suma parcial del hilo " + (k + 1) + ": " + hilos[k].getResultado());
            total += hilos[k].getResultado();
        }

        // Requisito 4: mostramos la suma total (0+1+...+99 = 4950)
        System.out.println("Suma total: " + total);
    }
}
