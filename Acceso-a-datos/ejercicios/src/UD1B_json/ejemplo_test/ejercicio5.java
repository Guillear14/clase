package ejemplo_test;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

// Muestra los productos con 50 unidades o menos y el almacén donde están.
public class ejercicio5 {

	// Muestra los productos con poco stock y su almacén.
	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		// Guardamos aquí el producto y su ubicación mientras lo revisamos.
		JSONObject prod,ubicacion;
		// json-simple devuelve los enteros como Long, por eso el stock se guarda en Long.
		Long stock;
		String almacen;
		try {
			// Leemos los productos del fichero.
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/productos.json"));
			
			// Revisamos el stock y el almacén de cada producto.
			for(Object prodObj: array) {
				prod=(JSONObject) prodObj;
				ubicacion = (JSONObject) prod.get("ubicacion");
				almacen = (String) ubicacion.get("almacen");
				stock = (Long) prod.get("stock");
				// Filtro: stock igual o inferior a 50.
				if( stock<=50) {
					System.out.println("nombre producto: "+prod.get("nombre_producto")+" "+almacen);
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
