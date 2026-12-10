package ejemplo_test;

import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileReader;

// Busca "Pantalones Levi's 501" y muestra todos sus datos.
public class ejercicio3 {
	// Busca un producto por nombre y muestra todos sus datos.
	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		// Aquí guardamos el producto que estamos revisando.
		JSONObject prod;
		
		try {
			// Leemos la lista de productos del fichero.
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/productos.json"));
			
			// Revisamos cada producto hasta encontrar el nombre indicado.
			for(Object prodObj: array) {
				prod = (JSONObject) prodObj;
				// Comparamos el nombre con equals (nunca con ==, que compara referencias).
				if (prod.get("nombre_producto").equals("Pantalones Levi's 501")) {
					// Al imprimir un JSONObject se muestra su contenido en formato JSON.
					System.out.println(prod);
				}
			}
			// Si falla la lectura o el formato del fichero, se informa aquí.
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();
		}catch (org.json.simple.parser.ParseException e) {
			e.printStackTrace();
		}
	}

}
