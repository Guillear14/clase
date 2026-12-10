package ejemplo_test;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

// Muestra el nombre de todos los productos guardados en productos.json.
public class ejercicio1 {
	// Lee los productos y muestra sus nombres.
	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		// Esta variable guarda cada producto mientras recorremos la lista.
		JSONObject prod;
		try {
			// Abrimos el fichero y leemos la lista de productos.
			// El fichero es un array JSON de productos ([ {...}, {...} ]).
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/productos.json"));
			// Revisamos los productos uno por uno.
			for(Object prodObj: array) {
				prod=(JSONObject) prodObj;
				// Mostramos el nombre guardado en cada producto.
				System.out.println("nombre de los productos: "+prod.get("nombre_producto"));
				}
			}
			catch(FileNotFoundException e) {
				e.printStackTrace();
			}catch(IOException e) {
				e.printStackTrace();
			}catch (org.json.simple.parser.ParseException e) {
				e.printStackTrace();
			}
	}

}
