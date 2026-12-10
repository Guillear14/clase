// Carpeta donde se guarda este archivo
package hilosIndependientes;

// Crea un tercer trabajador independiente que junta una palabra y un número
public class tercerhilo extends Thread {
	
	// Avisa que aquí viene la tarea de este trabajador
	@Override
	// Tarea que realiza al recibir la orden de inicio
	public void run() {
		// Cuenta con un bucle desde el 1 hasta el 5
		for(int i = 1;i<6;i++ ) {
		// Escribe en pantalla la palabra "algo" pegada al número
		System.out.println("algo"+i);
		// Fin de la vuelta
		}
	// Fin de la tarea
	}

// Fin de la clase tercerhilo
}
