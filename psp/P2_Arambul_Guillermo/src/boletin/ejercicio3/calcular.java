// Carpeta donde se guarda este archivo
package boletin.ejercicio3;

// Crea un ayudante calculador que realiza una tarea estadística según su turno
public class calcular extends Thread {
	// Cajitas para su turno (id), la suma, el mínimo inicial (10000), el máximo inicial (0) y la suma de pares
	int id, sumador = 0,nummin = 10000,nummax=0, sumadorPares;
	// Lista compartida donde están guardados los números sobre los que va a operar
	int[] numeros;
	
	// Instrucciones para preparar al calculador con su turno y la lista de números
	public calcular(int id, int[] numeros) {
		// Guarda el turno o tarea asignada en su cajita id
		this.id = id;
		// Guarda la lista de números en su propia cajita
		this.numeros = numeros;
	// Fin de la preparación
	}
	
	// Tarea que realiza el ayudante calculador al ponerse en marcha
	public void run() {
		// Pregunta si su tarea asignada es la 0 (buscar el número más grande)
		if(id == 0) {
			// Mira uno a uno los 1000 números de la lista
			for(int i = 0;i<1000;i++) {
				// Pregunta si el número de la casilla actual es mayor que el récord máximo
				if(nummax<numeros[i]) {
					// Si es mayor, guarda este nuevo número como el récord máximo
					nummax = numeros[i];
				// Fin de la comprobación
				}
			// Fin de la vuelta
			}
			
		// Pregunta si su tarea asignada es la 1 (buscar el número más pequeño)
		}else if(id==1) {
			// Mira uno a uno los 1000 números de la lista
			for(int i = 0;i<1000;i++) {
				// Pregunta si el número de la casilla actual es menor que el récord mínimo
				if(nummin>numeros[i]) {
					// Si es menor, guarda este nuevo número como el récord mínimo
					nummin = numeros[i];
				// Fin de la comprobación
				}
			// Fin de la vuelta
			}
			
		// Pregunta si su tarea asignada es la 2 (hacer la suma)
		}else if (id ==2) {
			// Repite 1000 veces la suma
			for(int i = 0; i<1000;i++) {
				// Va acumulando en su sumador
				sumador = sumador+numeros[1];
			// Fin de la vuelta
			}
		// Si es la tarea 3 (sumar números pares)
		}else {
			// Repite 1000 veces la comprobación y suma
			for(int i = 0; i<1000;i++) {
				// Pregunta si el número es par (si al dividir entre 2 sobra 0)
				if(numeros[i]%2==0) {
					// Si es par, añade el número de la posición i al acumulador de pares
					sumadorPares++;
				// Fin de la comprobación de par
				}
			// Fin de la vuelta
			}
			

		// Fin del bloque de tareas
		}
	// Fin de la tarea de calcular
	}

	// Entrega el número de tarea (id) a quien lo pida
	public int getId() {
		// Devuelve el id guardado
		return id;
	// Fin del método getId
	}

	// Permite cambiar el número de tarea desde fuera
	public void setId(int id) {
		// Guarda el nuevo id recibido
		this.id = id;
	// Fin del método setId
	}

	// Entrega el resultado de la suma a quien lo pida
	public int getSumador() {
		// Devuelve el valor acumulado en la suma
		return sumador;
	// Fin del método getSumador
	}

	// Permite fijar un nuevo valor a la suma desde fuera
	public void setSumador(int sumador) {
		// Guarda el nuevo valor en sumador
		this.sumador = sumador;
	// Fin del método setSumador
	}

	// Entrega el número mínimo encontrado a quien lo pida
	public int getNummin() {
		// Devuelve el valor mínimo guardado
		return nummin;
	// Fin del método getNummin
	}

	// Permite fijar un nuevo valor al mínimo desde fuera
	public void setNummin(int nummin) {
		// Guarda el nuevo mínimo recibido
		this.nummin = nummin;
	// Fin del método setNummin
	}

	// Entrega el número máximo encontrado a quien lo pida
	public int getNummax() {
		// Devuelve el valor máximo guardado
		return nummax;
	// Fin del método getNummax
	}

	// Permite fijar un nuevo valor al máximo desde fuera
	public void setNummax(int nummax) {
		// Guarda el nuevo máximo recibido
		this.nummax = nummax;
	// Fin del método setNummax
	}

	// Entrega la lista entera de números a quien la pida
	public int[] getNumeros() {
		// Devuelve la lista de números
		return numeros;
	// Fin del método getNumeros
	}

	// Permite asignar una nueva lista de números desde fuera
	public void setNumeros(int[] numeros) {
		// Guarda la nueva lista recibida
		this.numeros = numeros;
	// Fin del método setNumeros
	}
	
	

// Fin de la clase calcular
}
