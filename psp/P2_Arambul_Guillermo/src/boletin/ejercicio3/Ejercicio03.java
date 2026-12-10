// Carpeta donde se guarda este archivo
package boletin.ejercicio3;

// Trae la herramienta para inventar números al azar como tirando dados
import java.util.Random;

// Clase principal que genera 1000 números y pone a trabajar a 4 calculadores a la vez
public class Ejercicio03 {

	// Botón de encendido del programa
	public static void main(String[] args) {
		// Prepara una lista vacía con espacio para 1000 números
		int[] numeros = new int[1000];
		// Prepara la máquina que genera números al azar
		Random rand = new Random();
		// Bucle para llenar las 1000 casillas de la lista
		for(int i = 0; i<numeros.length; i++) {
			// En la casilla i mete un número al azar entre 0 y 1000
			numeros[i] = rand.nextInt(1001) + 0;
		// Fin de la vuelta de llenado
		}
		
		
		// Contrata al primer ayudante del archivo calcular con la tarea 0 (calcular el máximo)
		calcular c1 = new calcular(0,numeros);
		// Contrata al segundo ayudante del archivo calcular con la tarea 1 (calcular el mínimo)
		calcular c2 = new calcular(1,numeros);
		// Contrata al tercer ayudante del archivo calcular con la tarea 2 (calcular la suma)
		calcular c3 = new calcular(2,numeros);
		// Contrata al cuarto ayudante del archivo calcular con la tarea 3 (sumar números pares)
		calcular c4 = new calcular(3, numeros);
		
		// Le da la orden de empezar al primer ayudante calcular c1
		c1.start();
		// Le da la orden de empezar al segundo ayudante calcular c2 al mismo tiempo
		c2.start();
		// Le da la orden de empezar al tercer ayudante calcular c3 al mismo tiempo
		c3.start();
		// Le da la orden de empezar al cuarto ayudante calcular c4 al mismo tiempo
		c4.start();
		
		// Intenta esperar a que todos los ayudantes terminen sus cálculos
		try {
			// Espera quieto a que el ayudante calcular c1 termine
			c1.join();
			// Espera quieto a que el ayudante calcular c2 termine
			c2.join();
			// Espera quieto a que el ayudante calcular c3 termine
			c3.join();
			// Espera quieto a que el ayudante calcular c4 termine
			c4.join();
			// Por si algo interrumpe la espera
			// Muestra en la pantalla el número más grande encontrado
			System.out.println("el número maximo es: "+c1.getNummax());
			// Muestra en la pantalla el número más pequeño encontrado
			System.out.println("el número minimo es: "+c2.getNummin());
			// Muestra en la pantalla la suma total obtenida
			System.out.println("la suma total es: "+c3.getSumador());
			// Muestra en la pantalla la suma total de los números pares
			System.out.println("la cantidad de todos los numeros pares son: "+c4.getSumadorPares());
			}catch(Exception e) {
				// Muestra el fallo en pantalla si alguien interrumpió
				e.printStackTrace();
			// Fin del bloque de espera
			}

	// Fin del método principal
	}

// Fin de la clase Ejercicio03
}
