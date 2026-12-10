// Carpeta donde se guarda este archivo
package hilosIndependientes;

// Crea un segundo trabajador independiente que dice letras
public class segundohilo extends Thread {
	
	// Avisa que aquí viene la tarea asignada
	@Override
	// Tarea que realiza el trabajador al arrancar
	public void run() {
		// Hace un recorrido con letras desde la 'a' hasta la 'e'
		for(char i= 'a'; i<'f';i++) {
			// Escribe la letra actual en la pantalla
			System.out.println(i);
		// Fin de la vuelta
		}
	// Fin de la tarea
	}
// Fin de la clase segundohilo
}
