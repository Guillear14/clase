// Dice en qué carpeta organizada está guardado este archivo
package defaul;
// Crea un trabajador independiente que sabe trabajar al mismo tiempo que otros
public class Sumador extends Thread {

	// Una cajita para guardar la cuenta de la suma, que empieza valiendo cero
	int resultado = 0;

	// Avisa que aquí están las instrucciones exactas de lo que hará este trabajador
	@Override
	// Este bloque contiene la tarea que el trabajador realiza cuando le dicen que empiece
	public void run() {
		// Hace una repetición contando números desde el 1 hasta llegar al 5
		for (int i = 1; i <= 5; i++) {
			// Añade el número actual a la cajita de la suma acumulada
			resultado += i;
			// Muestra un mensaje en pantalla diciendo qué número acaba de sumar
			System.out.println("Hilo: sumo " + i);
			// Intenta hacer una pausa controlada
			try {
				// Se queda dormido descansando durante 300 milisegundos
				Thread.sleep(300);
			// Por si alguien lo despierta antes de tiempo de forma inesperada
			} catch (InterruptedException e) {
			// Si lo interrumpen, simplemente sigue adelante sin romperse
			}
		// Termina una vuelta del contador y pasa al siguiente número
		}
	// Termina la tarea del trabajador
	}

	// Un cartel que le enseña y le entrega el número final guardado a quien se lo pida (como a Ejercicio01)
	public int getResultado() {
		// Devuelve el valor acumulado que tiene la cajita resultado
		return resultado;
	// Cierra el método que entrega el resultado
	}

// Cierra la clase del trabajador Sumador
}
