// Carpeta donde se guarda este archivo
package boletin.ejercicio1;

// Crea un ayudante que simula descargar un archivo por internet
public class descarga extends Thread {
	// Cajita para guardar el número identificador del archivo o descarga
	int id;

	// Instrucciones para preparar la descarga con su número
	public descarga(int id) {
		// Guarda el número en su propia cajita
		this.id = id;
	// Fin de la preparación
	}
	
	// Tarea que realiza el ayudante cuando empieza a descargar
	public void run() {
		// Intenta hacer la descarga simulada
		try {
		// Pregunta si le tocó descargar el archivo número 1
		if(id == 1) {
			// Avisa en pantalla que empieza a descargar el archivo 1 y tardará 3 segundos
			System.out.println("voy a descargar el archivo 1 y voy a tardar 3000ms");
			// Hace una pausa de 3000 milisegundos simulando que se descarga
			Thread.sleep(3000);
		// Pregunta si le tocó descargar el archivo número 2
		}else if(id ==2) {
			// Avisa en pantalla que empieza a descargar el archivo 2 y tardará 2 segundos
			System.out.println("voy a descargar el archivo 2 y voy a tardar 2000ms");
			// Hace una pausa de 2000 milisegundos simulando la descarga
			Thread.sleep(2000);
		// Si es cualquier otro número (el archivo 3 u otro)
		}else {
			// Avisa en pantalla que descarga el archivo restante y tardará 4 segundos
			System.out.println("voy a descargar el archivo 4 y voy a tardar 4000ms");
			// Hace una pausa de 4000 milisegundos simulando la descarga
			Thread.sleep(4000);
		// Fin del bloque condicional
		}
		// Por si alguien cancela o interrumpe la descarga a mitad de camino
		}catch (InterruptedException e) {
            // Muestra el fallo de interrupción en pantalla
            e.printStackTrace();
        // Fin del bloque de control
        }
	// Fin de la tarea de descarga
	}
	

// Fin de la clase descarga
}
