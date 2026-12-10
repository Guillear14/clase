// Carpeta donde se guarda este archivo
package ejercicio1y2;

// Crea un trabajador independiente que sabe correr por su cuenta
public class saludador extends Thread {
	// Cajita para recordar qué número o modo de saludo le asignan
	int modulo;
	// Instrucciones para preparar al trabajador con su número
	public saludador(int modulo) {
		// Guarda el número que le pasaron dentro de su cajita
		this.modulo = modulo;
	// Fin de la preparación del trabajador
	}
	// Las instrucciones de la tarea que hace el trabajador al arrancar
	public void run() {
		// Pregunta si el número guardado es igual a 1
		if(modulo==1) {
		// Si es 1, repite lo de adentro 3 veces
		for(int i = 0; i<3;i++) {
		// Escribe "hola" en la pantalla
		System.out.println("hola");
		// Fin de la vuelta
		}
		// Si el número no es 1, hace esto otro
		}else {
			// Repite lo de adentro 3 veces
			for(int i = 0; i<3;i++) {
				// Escribe "Adios" en la pantalla
				System.out.println("Adios");
				// Fin de la vuelta
				}
		// Fin del bloque alternativo
		}
	// Fin de la tarea del trabajador
	}
// Fin de la clase saludador
}
