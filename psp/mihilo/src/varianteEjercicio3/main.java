// Carpeta donde se guarda este archivo
package varianteEjercicio3;

// Programa principal que organiza la carrera entre varios corredores
public class main {

	// Botón de encendido del programa
	public static void main(String[] args) {
		// Crea al primer corredor pidiendo la plantilla del archivo trabajador con el nombre "Ana"
		trabajador ana = new trabajador("Ana");
		// Crea al segundo corredor pidiendo la plantilla del archivo trabajador con el nombre "Luis"
		trabajador luis = new trabajador("Luis");
		// Crea al tercer corredor pidiendo la plantilla del archivo trabajador con el nombre "Marta"
		trabajador marta = new trabajador("Marta");
		
		// Muestra en pantalla el cartel de que empieza la competición
		System.out.println("¡Comienza la carrera!");
		// Le da la orden de salida a Ana para que empiece a correr
		ana.start();
		// Le da la orden de salida a Luis para que empiece a correr a la vez
		luis.start();
		// Le da la orden de salida a Marta para que empiece a correr a la vez
		marta.start();
		// Intenta esperar a que todos los corredores lleguen a la meta
		try {
			// El árbitro espera a que Ana termine todas sus vueltas
			ana.join();
			// El árbitro espera a que Luis termine todas sus vueltas
			luis.join();
			// El árbitro espera a que Marta termine todas sus vueltas
			marta.join();
		// Por si algo interrumpe la espera de la carrera
		} catch (InterruptedException e) {
			// Muestra el fallo si la espera se interrumpió
			e.printStackTrace();
		// Fin del bloque de espera
		}
		
		// Muestra en pantalla que todos los corredores han terminado la carrera
		System.out.println("¡Carrera terminada!");
	// Fin del método principal
	}
// Fin de la clase principal
}
