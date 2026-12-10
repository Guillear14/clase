// Carpeta donde se guarda este archivo
package syncronyce;

// Programa que simula una cuenta de banco compartida entre dos personas a la vez
public class cuenta {
		// Una cajita compartida con el dinero total de la cuenta, que empieza en 1000 euros
		private static int saldo = 1000;
	// Molde para un trabajador que se encarga de meter dinero en la cuenta
	static class Ingresador extends Thread {
		
		// Avisa que aquí viene la tarea del que mete dinero
		@Override
		// Tarea que realiza el ingresador al ponerse a trabajar
		public void run() {
			// Repite el ingreso 1000 veces seguidas
			for(int i = 0; i < 1000; i++) {
				// Pone un cerrojo a la cuenta para que nadie toque el dinero al mismo tiempo
				synchronized(cuenta.class) {
					// Suma 10 euros al saldo de la cuenta
					saldo = saldo + 10;
				// Quita el cerrojo para que otros puedan usar la cuenta
				}
			// Fin de una vuelta de ingreso
			}
		// Fin de la tarea de ingresar
		}	
	// Fin del molde del ingresador
	}
	// Molde para un trabajador que se encarga de sacar dinero de la cuenta
	static class Retirador extends Thread {
		// Avisa que aquí viene la tarea del que saca dinero
		@Override
		// Tarea que realiza el retirador al ponerse a trabajar
		public void run() {
			// Repite la retirada 500 veces seguidas
			for(int i = 0; i < 500; i++) {
				// Pone un cerrojo exclusivo para que nadie toque el dinero al mismo tiempo
				synchronized(cuenta.class) {
					// Resta 10 euros al saldo de la cuenta
					saldo = saldo - 10;
				// Quita el cerrojo de la cuenta
				}
			// Fin de una vuelta de retirada
			}
		// Fin de la tarea de retirar
		}
	// Fin del molde del retirador
	}

	// Botón de encendido del programa bancario
	public static void main(String[] args) {
		// Contrata al trabajador que mete dinero
		Ingresador ingresa = new Ingresador();
		// Contrata al trabajador que saca dinero
		Retirador retirar = new Retirador();
		// Da la orden de empezar al que mete dinero
		ingresa.start();
		// Da la orden de empezar al que saca dinero al mismo tiempo
		retirar.start();
		// Intenta esperar a que ambos terminen tranquilamente
		try {
			// El programa espera aquí quieto hasta que el ingresador acabe todas sus sumas
			ingresa.join();
			// El programa espera aquí quieto hasta que el retirador acabe todas sus restas
			retirar.join();
		// Por si algo interrumpe la espera por sorpresa
		} catch(InterruptedException e) {
			// Muestra el fallo en pantalla si alguien interrumpió la espera
			e.printStackTrace();
		// Fin del bloque de espera
		}
		// Muestra en pantalla el saldo final exacto que quedó en la cuenta
		System.out.println(saldo); 
	// Fin del método principal
	}
// Fin de la clase cuenta
}
