// Carpeta donde se guarda este archivo
package ejercicio1y2;

// Archivo principal que organiza y arranca a todos los trabajadores
public class main {
	// Botón de encendido donde arranca el programa
	public static void main(String[] args) {
		// Prepara la primera tarea usando la plantilla del archivo hola con el número 1
		hola h1 = new hola(1);
		// Prepara la segunda tarea usando la plantilla del archivo hola con el número 2
		hola h2 = new hola(2);
		// Contrata un primer hilo trabajador y le encarga la tarea h1 de hola
		Thread hilo1 = new Thread(h1);
		// Contrata un segundo hilo trabajador y le encarga la tarea h2 de hola
		Thread hilo2 = new Thread(h2);
		// Da la orden de salida al primer hilo para que empiece a saludar
		hilo1.start();
		// Da la orden de salida al segundo hilo para que empiece a despedirse
		hilo2.start();
		
		// Crea un trabajador directo usando la plantilla del archivo saludador con el modo 1
		saludador t1 = new saludador(1);
		// Crea otro trabajador directo usando la plantilla del archivo saludador con el modo 2
		saludador t2 = new saludador(2);
		// Le dice al trabajador t1 de saludador que empiece a trabajar
		t1.start();
		// Le dice al trabajador t2 de saludador que empiece a trabajar
		t2.start();
	// Fin del método principal
	}
// Fin de la clase principal
}
