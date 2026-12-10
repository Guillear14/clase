// Carpeta donde se guarda este archivo
package ejercicio1y2;

// Crea una ventana que además sabe funcionar como una tarea para un hilo
public class hola extends java.awt.Frame implements Runnable {
	// Cajita para recordar qué modo o número le han asignado
	int modulo;
	// Instrucciones para preparar esta tarea recibiendo un número
	public hola(int modulo) {
		// Guarda el número que le dieron dentro de su cajita modulo
		this.modulo = modulo;
	// Fin de la preparación
	}
	// Tarea que se ejecutará cuando el hilo se ponga a trabajar
	public void run() {
		// Pregunta si su número asignado es igual a 1
		if(modulo==1) {
		// Si es 1, repite 3 veces lo siguiente
		for(int i = 0; i<3;i++) {
		// Muestra la palabra "hola" en la pantalla
		System.out.println("hola");
		// Fin de una vuelta del bucle
		}
		// Si el número no era 1, hace esta otra parte
		}else {
			// Repite 3 veces lo siguiente
			for(int i = 0; i<3;i++) {
				// Muestra la palabra "Adios" en la pantalla
				System.out.println("Adios");
				// Fin de una vuelta del bucle
				}
		// Fin del bloque si no era 1
		}
	// Fin de la tarea
	}
// Fin de la clase hola
}
