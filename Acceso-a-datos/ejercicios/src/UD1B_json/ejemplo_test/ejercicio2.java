package ejemplo_test;

import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileReader;

// Muestra el nombre y el precio de los productos cuyo tipo es "Ropa".
public class ejercicio2 {

	// Busca la ropa y muestra su nombre y precio.
	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		// Aquí guardamos el producto que estamos revisando.
		JSONObject prod;
		
		try {
			// Leemos todos los productos del fichero.
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/productos.json"));
			
			// Comprobamos el tipo de cada producto.
			for(Object prodObj: array) {
				prod = (JSONObject) prodObj;
				// Filtramos: solo los productos cuyo tipo sea "Ropa".
				if (prod.get("tipo_producto").equals("Ropa")) {
					System.out.println("nombre Producto: " + prod.get("nombre_producto")+" y el precio es: "+prod.get("precio"));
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
