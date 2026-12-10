// Dice en qué carpeta organizada está guardado este archivo
package defaul;

// Trae una herramienta para poder hacer listas de cosas
import java.util.ArrayList;
// Trae el molde general que define cómo funciona una lista
import java.util.List;

// Plantilla para crear una libreta donde guardar números y datos
public class Vector {
	// Una lista privada para ir metiendo números enteros en fila
	private List<Integer> datos;
	// Un texto privado para ponerle un nombre identificativo a la libreta
	private String nombre;
	// Tres cajitas para guardar la suma total, la media y el tamaño máximo
	private int suma, media, tamanyo;
	// Las instrucciones de cómo fabricar una libreta cuando nos dan un nombre y un tamaño
	public Vector(String nombre, int tamanyo) {
		// Llama a la preparación básica por defecto de Java
		super();
		// Prepara la lista vacía lista para llenarse de números
		this.datos = new ArrayList<Integer>();
		// Guarda el nombre que le pasaron dentro de su propia cajita de nombre
		this.nombre = nombre;
		// Deja la suma empezando en cero
		this.suma = 0;
		// Deja la media empezando en cero
		this.media = 0;
		// Guarda el tamaño que le pidieron en su propia cajita de tamaño
		this.tamanyo = tamanyo;
	// Fin de la preparación de la libreta
	}
	
	
// Fin de la plantilla de la libreta Vector
}
