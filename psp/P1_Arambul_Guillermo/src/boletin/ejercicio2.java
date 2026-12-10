package boletin;

// Ejercicio 2: start() frente a run()
public class ejercicio2 {

    // Hilo que imprime el nombre del hilo que está ejecutando run()
    static class HiloNombre extends Thread {
        @Override
        public void run() {
            System.out.println("Dentro de run(): " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) {

        // 1) Llamamos a run() directamente.
        //    Es un método normal, así que lo ejecuta el hilo principal.
        HiloNombre h1 = new HiloNombre();
        h1.run();
        // Resultado: aparece "main"

        // 2) Creamos otro objeto, le ponemos el nombre "Trabajador" y llamamos a start().
        //    start() crea un hilo nuevo y ejecuta run() dentro de él.
        HiloNombre h2 = new HiloNombre();
        h2.setName("Trabajador");
        h2.start();
        // Resultado: aparece "Trabajador"

        // 3) Nombre del hilo principal
        System.out.println("Hilo principal: " + Thread.currentThread().getName());

        // Pregunta: ¿qué ocurre si llamas dos veces a start() sobre el mismo objeto?
        // Respuesta: un Thread solo puede arrancarse una vez. La segunda llamada
        // lanza IllegalThreadStateException. Lo demostramos a continuación.
        try {
            h2.start();
        } catch (IllegalThreadStateException e) {
            System.out.println("Error al llamar a start() por segunda vez: " + e);
        }
    }
}