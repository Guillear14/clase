// Dice en qué carpeta organizada está guardado este archivo
package defaul;

// Aquí empieza el programa principal que se encarga de dar las órdenes
public class Ejercicio01 {

	// Este es el botón de encendido que arranca todo el programa
	public static void main(String[] args) throws InterruptedException {
		// Contrata y crea un nuevo ayudante usando las instrucciones del archivo Sumador
		Sumador hilo = new Sumador();
		// Le da la orden al ayudante Sumador para que empiece a trabajar por su cuenta
		hilo.start();

		// Se queda de brazos cruzados esperando obligatoriamente a que el ayudante termine
		hilo.join(); // PRUEBA: comenta esta línea y vuelve a ejecutar

		// Le pide al archivo Sumador su resultado final y lo muestra escrito en la pantalla
		System.out.println("Main: el resultado es " + hilo.getResultado());
	// Cierra el bloque del botón de encendido
	}
// Cierra el bloque del programa principal
}
