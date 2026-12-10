// Carpeta donde se guarda este archivo
package boletin.ejercicio1;

// Clase principal que coordina varias descargas a la vez
public class Ejercicio01 {

	// Botón de encendido del programa
	public static void main(String[] args) {
		// Contrata al primer ayudante usando el archivo descarga con el identificador 1
		descarga d1 = new descarga(1);
		// Contrata al segundo ayudante usando el archivo descarga con el identificador 2
		descarga d2 = new descarga(2);
		// Contrata al tercer ayudante usando el archivo descarga con el identificador 3
		descarga d3 = new descarga(3);
		
		// Le da la orden de salida a la primera descarga para empezar a descargar
		d1.start();
		// Le da la orden de salida a la segunda descarga para empezar al mismo tiempo
		d2.start();
		// Le da la orden de salida a la tercera descarga para empezar al mismo tiempo
		d3.start();
		
		// Intenta esperar a que terminen todas antes de seguir adelante
		try {
		// Espera quieto a que termine por completo la descarga d1
		d1.join();
		// Espera quieto a que termine por completo la descarga d2
		d2.join();
		// Espera quieto a que termine por completo la descarga d3
		d3.join();
		// Por si alguna descarga falla o se interrumpe
		}catch(Exception e) {
			// Muestra el error en la pantalla si algo falló
			e.printStackTrace();
		// Fin del bloque de espera
		}
		// Muestra en la pantalla el mensaje de que todas las descargas ya terminaron
		System.out.println("Todas las descargas han finalizado");
	// Fin del método principal
	}

// Fin de la clase Ejercicio01
}
