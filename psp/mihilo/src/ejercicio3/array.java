// Carpeta donde se guarda este archivo
package ejercicio3;
// Trae la herramienta para hacer listas de cosas
import java.util.ArrayList;
// Trae el molde básico de cómo funcionan las listas
import java.util.List;
// Crea un trabajador independiente
class Hilo extends Thread {
	// Cajita para guardar el número identificador del trabajador
	int id;
	// Preparación del trabajador guardando su número identificador
	public Hilo(int nombre) {this.id = nombre;}
	// Avisa que aquí viene la tarea obligatoria del trabajador
	@Override
	// Tarea que realiza el trabajador al empezar
	public void run() {
			// Intenta hacer lo siguiente con cuidado
			try {
				// Calcula un tiempo al azar entre medio segundo y 10 segundos
				long tiempoEspera = (long) (Math.random() * (10000 - 500))+500;
				// Muestra en pantalla quién es y cuántos milisegundos se va a dormir
				System.out.println("hola soy: " + id + " y voy a dormir: " + tiempoEspera);
				// El trabajador se queda completamente dormido ese tiempo
				Thread.sleep(tiempoEspera);
				// Al despertar, muestra en pantalla que ya se ha despertado
				System.out.println("Hola, soy el hilo "+id+" y ya me he despertado");
			// Por si alguien lo despierta antes de tiempo de golpe
			} catch (InterruptedException e) {
				// Muestra en pantalla el aviso si hubo algún fallo al interrumpir
				e.printStackTrace();
			// Fin del bloque de control
			}
		// Fin de la tarea del trabajador
		}
	// Fin de la clase Hilo
	}
// Clase principal que crea la lista de trabajadores
public class array {
	// Botón de encendido del programa
	public static void main(String[] args) {
		// Crea una lista vacía para meter adentro a los trabajadores Hilo
		List<Hilo> multihilos = new ArrayList<Hilo>();
		// Crea al trabajador número 0
		Hilo h1 = new Hilo(0);
		// Crea al trabajador número 1
		Hilo h2 = new Hilo(1);
		// Crea al trabajador número 2
		Hilo h3 = new Hilo(2);
		// Crea al trabajador número 3
		Hilo h4 = new Hilo(3);
		// Crea al trabajador número 4
		Hilo h5 = new Hilo(4);
		
		// Guarda al trabajador h1 dentro de la lista
		multihilos.add(h1);
		// Guarda al trabajador h2 dentro de la lista
		multihilos.add(h2);
		// Guarda al trabajador h3 dentro de la lista
		multihilos.add(h3);
		// Guarda al trabajador h4 dentro de la lista
		multihilos.add(h4);
		// Guarda al trabajador h5 dentro de la lista
		multihilos.add(h5);
		
		// Va tomando a cada trabajador de la lista uno por uno
		for(Hilo hilo:multihilos) {
			// Le da la orden de empezar a trabajar a cada uno
			hilo.start();
		// Fin del recorrido de la lista
		}
		// Muestra en pantalla que el programa principal ya terminó de dar las órdenes
		System.out.println("El hilo principal ha terminado");
	// Fin del método principal
	}
// Fin de la clase array
}
