// Carpeta donde se guarda este archivo
package varianteEjercicio3;

// Crea un corredor independiente que compite en una carrera
public class trabajador extends Thread {
	// Cajita de texto para guardar el nombre del corredor
	String nombre;
	// Número de vueltas que tiene que dar el corredor en la pista (10 vueltas)
	int vueltasTotales = 10;
	// Instrucciones para preparar al corredor asignándole su nombre
	public trabajador(String nombre) {
		// Guarda el nombre que le pasaron en su propia cajita
		this.nombre = nombre;
	// Fin de la preparación
	}
	// Avisa que aquí viene la carrera que correrá el corredor
	@Override
	// Tarea que realiza el corredor durante la carrera
	public void run() {
		// Hace un bucle para dar las vueltas una a una, desde la 1 hasta la 10
		for (int i = 1; i <= vueltasTotales; i++) {
			// Intenta dar la vuelta y descansar un tiempo
			try {
				// Calcula un tiempo de descanso al azar entre 100 y 500 milisegundos
				long tiempoEspera = (long) (Math.random() * 401) + 100;
				// El corredor se cansa y descansa ese ratito
				Thread.sleep(tiempoEspera);
				// Muestra en pantalla qué vuelta completó y cuántos milisegundos tardó
				System.out.println(nombre + " ha completado la vuelta " + i + " (tardó " + tiempoEspera + "ms)");
			// Por si alguien lo despierta o frena a la fuerza
			} catch (InterruptedException e) {
				// Muestra el aviso de fallo si fue interrumpido
				e.printStackTrace();
			// Fin del bloque de descanso
			}
		// Fin de una vuelta a la pista
		}
		
		// Muestra en pantalla en mayúsculas que este corredor ya cruzó la línea de meta
		System.out.println(">>> ¡" + nombre.toUpperCase() + " HA LLEGADO A LA META! <<<");
	// Fin de la carrera del corredor
	}
// Fin de la clase trabajador
}
