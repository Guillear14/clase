// Carpeta donde se guarda este archivo
package hilosIndependientes;

// Crea un trabajador independiente que cuenta números
public class primerhilo extends Thread {
	
	// Avisa que aquí viene la tarea que sabe hacer
	@Override
	// Tarea que realiza el trabajador al empezar
	public void run() {
		// Cuenta con un bucle desde el 1 hasta el 5
		for(int i = 1; i<6;i++) {
		// Escribe en la pantalla el número actual
		System.out.println(i);
		// Fin de la vuelta
		}
	// Fin de la tarea
	}
// Fin de la clase primerhilo
}
