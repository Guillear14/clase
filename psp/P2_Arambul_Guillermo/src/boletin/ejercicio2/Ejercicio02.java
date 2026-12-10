// Carpeta donde se guarda este archivo
package boletin.ejercicio2;

// Clase principal que reparte una suma gigante entre 4 ayudantes a la vez
public class Ejercicio02 {

	// Botón de encendido del programa
	public static void main(String[] args) {
		// Prepara una lista vacía con 100 huecos para números
		int[] numeros = new int[100];
		int sumador = 0;
		
		// Bucle para rellenar los 100 huecos con los números del 0 al 99
		for(int i = 0; i<numeros.length; i++) {
			// En la posición i guarda el número i
			numeros[i] = i;
		// Fin de la vuelta de llenado
		}
		
		// Contrata al ayudante s1 usando el archivo SumaArray para el primer cuarto (0 a 24)
		SumaArray s1 = new SumaArray(0,numeros);
		// Contrata al ayudante s2 usando el archivo SumaArray para el segundo cuarto (25 a 49)
		SumaArray s2 = new SumaArray(1,numeros);
		// Contrata al ayudante s3 usando el archivo SumaArray para el tercer cuarto (50 a 74)
		SumaArray s3 = new SumaArray(2,numeros);
		// Contrata al ayudante s4 usando el archivo SumaArray para el cuarto cuarto (75 a 99)
		SumaArray s4 = new SumaArray(3,numeros);
		
		// Le dice al ayudante s1 que empiece a sumar su parte
		s1.start();
		// Le dice al ayudante s2 que empiece a sumar su parte al mismo tiempo
		s2.start();
		// Le dice al ayudante s3 que empiece a sumar su parte al mismo tiempo
		s3.start();
		// Le dice al ayudante s4 que empiece a sumar su parte al mismo tiempo
		s4.start();
		
		// Intenta esperar a que todos terminen de sumar
		try {
			// Espera quieto a que el ayudante s1 termine su suma
			s1.join();
			// Espera quieto a que el ayudante s2 termine su suma
			s2.join();
			// Espera quieto a que el ayudante s3 termine su suma
			s3.join();
			// Espera quieto a que el ayudante s4 termine su suma
			s4.join();
			// Por si algo interrumpe la espera de los hilos

			
			sumador = sumador+s1.getSumador()+s2.getSumador()+s3.getSumador()+s4.getSumador();
			
			
			}catch(Exception e) {
				// Muestra el fallo en pantalla si alguien interrumpió
				e.printStackTrace();
			// Fin del bloque de espera
			}
		// Muestra un mensaje anunciando que todos los ayudantes terminaron
		System.out.println("ya han terminado de sumar");
		// Le pide al archivo SumaArray s1 su suma y la muestra en pantalla
		System.out.println("suma primer cuarto: "+s1.getSumador());
		// Le pide al archivo SumaArray s2 su suma y la muestra en pantalla
		System.out.println("suma segundo cuarto: "+s2.getSumador());
		// Le pide al archivo SumaArray s3 su suma y la muestra en pantalla
		System.out.println("suma tercer cuarto: "+s3.getSumador());
		// Le pide al archivo SumaArray s4 su suma y la muestra en pantalla
		System.out.println("suma cuarto cuarto: "+s4.getSumador());

		// Muestra la suma total de los 4 ayudantes
		System.out.println("suma total: "+sumador);

	// Fin del método principal
	}

// Fin de la clase Ejercicio02
}
