package ejemplo_test;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

// Muestra los productos que tienen "Deportes" entre sus categorías.
public class ejercicio8 {
	// Busca y muestra los productos de la categoría Deportes.
	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		// Guardamos el producto actual mientras revisamos sus categorías.
		JSONObject prod;
		try {
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/productos.json"));
			// Revisamos los productos uno por uno.
			for(Object prodObj: array) {
				prod=(JSONObject) prodObj;
				// Cada producto tiene una lista de categorías.
				JSONArray categorias = (JSONArray) prod.get("categorias");
				for(Object cat: categorias) {
					// Si alguna categoría es "Deportes", mostramos el producto.
					// Nota: si el producto tiene "Deportes" varias veces, se imprimirá varias veces.
					if(cat.equals("Deportes")) {
						System.out.println("los productos de Deportes son: "+prod.get("nombre_producto"));
					}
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
