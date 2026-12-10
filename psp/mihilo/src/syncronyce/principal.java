// Carpeta donde se guarda este archivo
package syncronyce;

// Programa que hace subir un contador entre dos hilos a la vez sin equivocarse
public class principal {
	// Una cajita compartida para contar que empieza en cero
	private static int contador = 0;
	// Molde para crear un trabajador que sume números al contador
	static class Incrementador extends Thread {
		// Avisa que aquí viene la tarea del trabajador
		@Override
		// Tarea que realiza este trabajador al activarse
		public void run() {
			// Repite la suma 100.000 veces
			for(int i = 0; i<100000;i++) {
				// Bloquea el acceso para que solo este hilo pueda sumar en este instante
				synchronized(principal.class) {
				// Le suma uno al contador compartido
				contador++;
				// Desbloquea el acceso para que el otro pueda entrar
				}
			// Fin de la vuelta
			}
		// Fin de la tarea
		}
	// Fin del molde del trabajador Incrementador
	}
	// Botón de encendido del programa
	public static void main(String[] args) {
		// Contrata al primer ayudante para sumar
		Incrementador icrementar = new Incrementador();
		// Contrata al segundo ayudante para sumar
		Incrementador incrementar2 = new Incrementador();
		// Pone a trabajar al primer ayudante
		icrementar.start();
		// Pone a trabajar al segundo ayudante al mismo tiempo
		incrementar2.start();
		// Intenta esperar a que los dos terminen
		try{
		// Espera a que el primer ayudante termine sus 100.000 sumas
		icrementar.join();
		// Espera a que el segundo ayudante termine sus 100.000 sumas
		incrementar2.join();
		// Por si se produce una interrupción mientras esperaba
		}catch(InterruptedException e) {
		// Si lo interrumpen no hace nada y continúa
		}
		// Muestra en pantalla el valor final del contador (debe ser 200.000)
		System.out.println("contador final: "+contador);
	// Fin del método principal
	}
// Fin de la clase principal
}
