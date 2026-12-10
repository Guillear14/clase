// Carpeta donde se guarda este archivo
package boletin.ejercicio2;

// Crea un ayudante que suma una cuarta parte de una lista de números
public class SumaArray extends Thread {
	// Cajita para su número de turno (id) y cajita donde acumula la suma empezando en cero
	int id, sumador = 0;
	// Una lista de números enteros donde trabajará
	int[] numeros;
	
	// Instrucciones para preparar al ayudante con su turno y la lista de números
	public SumaArray(int id, int[] numeros) {
		// Guarda el número de turno asignado
		this.id = id;
		// Guarda la lista de números compartida
		this.numeros = numeros;
	// Fin de la preparación
	}
	
	// Tarea que realiza el ayudante para sumar su parte
	public void run() {
		// Pregunta si le toca el primer cuarto (turno 0)
		if(id == 0) {
			// Recorre las 25 primeras posiciones (del 0 al 24)
			for(int i = 0; i<25;i++) {
				// Suma el número de esa casilla a su acumulador
				sumador = sumador+numeros[i];
			// Fin de la vuelta
			}
		// Pregunta si le toca el segundo cuarto (turno 1)
		}else if(id==1) {
			// Recorre las siguientes 25 posiciones (del 25 al 49)
			for(int i = 0; i<25;i++) {
				// Suma el número saltando las 25 primeras casillas
				sumador = sumador+numeros[(i+25)];
			// Fin de la vuelta
			}
		// Pregunta si le toca el tercer cuarto (turno 2)
		}else if (id ==2) {
			// Recorre las siguientes 25 posiciones (del 50 al 74)
			for(int i = 0; i<25;i++) {
				// Suma el número saltando las 50 primeras casillas
				sumador = sumador+numeros[(i+50)];
			// Fin de la vuelta
			}
		// Si es el último cuarto (turno 3)
		}else {
			// Recorre las últimas 25 posiciones (del 75 al 99)
			for(int i = 0; i<25;i++) {
				// Suma el número saltando las 75 primeras casillas
				sumador = sumador+numeros[(i+75)];
			// Fin de la vuelta
			}
		// Fin del bloque de comprobación de cuartos
		}
	// Fin de la tarea de suma
	}

	// Entrega el número identificador del ayudante a quien lo pida
	public long getId() {
		// Devuelve el id guardado
		return id;
	// Fin del método getId
	}

	// Permite cambiar el número identificador del ayudante desde fuera
	public void setId(int id) {
		// Guarda el nuevo id recibido
		this.id = id;
	// Fin del método setId
	}

	// Entrega la suma acumulada de su cuarto a quien se la pida (como a Ejercicio02)
	public int getSumador() {
		// Devuelve el total sumado por este hilo
		return sumador;
	// Fin del método getSumador
	}

	// Permite cambiar o reiniciar el total de la suma desde fuera
	public void setSumador(int sumador) {
		// Guarda el nuevo valor recibido
		this.sumador = sumador;
	// Fin del método setSumador
	}

	// Entrega la lista entera de números a quien la pida
	public int[] getNumeros() {
		// Devuelve la lista guardada
		return numeros;
	// Fin del método getNumeros
	}

	// Permite cambiar la lista de números desde fuera
	public void setNumeros(int[] numeros) {
		// Guarda la nueva lista recibida
		this.numeros = numeros;
	// Fin del método setNumeros
	}
	
	

// Fin de la clase SumaArray
}
