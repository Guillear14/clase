// Carpeta donde se guarda este archivo
package ejercicio4;
// Clase para hacer pruebas de qué hilo corre con más prioridad
public class Exercise04_ThreadPriorities {
    // Molde para crear un trabajador con nombre propio
    static class MyThread extends Thread {
        // Cajita de texto para guardar el nombre del trabajador
        String name;
        
        // Preparación del trabajador asignándole su nombre
        public MyThread(String name) {
            // Guarda el nombre que le pasaron en su propia cajita
            this.name = name;
        // Fin de la preparación
        }
        
        // Avisa que aquí viene la tarea del trabajador
        @Override
        // Tarea que realiza el trabajador cuando empieza
        public void run() {
            // Hace un bucle repitiendo 10.000 veces
            for (int i = 0; i < 10000; i++) {
                // Escribe en pantalla su nombre y el número por el que va
                System.out.println(this.name + "\t" + i);
                //Thread.yield(); // Opcional: cede el paso a otro hilo si está descomentado
            // Fin de la vuelta
            }
        // Fin de la tarea
        }
    // Fin del molde del trabajador MyThread
    }
    
    // Botón de encendido del programa
    public static void main(String[] args) {
    	/*
    	 * 1. Ejecución por defecto: Sale todo mezclado y al azar. Como los dos hilos 
    	 * tienen la prioridad por defecto (5), el SO hace un poco lo que quiere y los va alternando.
    	 * 
    	 * 2. Efecto de Thread.yield(): Ahora se alternan mucho mejor. Básicamente el hilo 
    	 * le dice a la CPU "cedo mi turno", así que se reparten el tiempo de forma más justa.
    	 * 
    	 * 3. Prioridad máxima a t1: El hilo t1 acapara todo el procesador. Imprime casi todo 
    	 * del tirón y t2 se queda bastante rezagado esperando su hueco.
    	 * 
    	 * 4. Prioridades extremas (t2 máx, t1 mín): Pasa justo al revés. El t2 se come toda la CPU 
    	 * y termina rapidísimo, mientras que el pobre t1 casi ni rasca tiempo de ejecución.
    	 */
    	
        // Crea el primer trabajador llamado "T 1:"
        MyThread t1 = new MyThread("T 1:");
        // Crea el segundo trabajador llamado "T 2:"
        MyThread t2 = new MyThread("T 2:");
        
        //t1.setPriority(Thread.MAX_PRIORITY); // Opcional: darle máxima preferencia al trabajador 1
       
        //t2.setPriority(Thread.MAX_PRIORITY); // Opcional: darle máxima preferencia al trabajador 2
        //t1.setPriority(Thread.MIN_PRIORITY); // Opcional: darle mínima preferencia al trabajador 1
        
        // Da la orden de salida al trabajador t1
        t1.start();
        // Da la orden de salida al trabajador t2
        t2.start();
    // Fin del método principal
    }
// Fin de la clase Exercise04_ThreadPriorities
}
