package ejemplo_test;

import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileReader;

// Muestra el nombre y el stock de los productos baratos del "Almacén 1".
public class ejercicio4 {
	// Busca productos baratos que están en el Almacén 1.
	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		// Estas variables guardan los datos que necesitamos comprobar.
		JSONObject prod,ubicacion;
		double precio;
		String almacen;
		try {
			// Leemos la lista completa de productos.
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/productos.json"));
			// Revisamos cada producto y su ubicación.
			for(Object prodObj: array) {
				prod=(JSONObject) prodObj;
				// "ubicacion" es un objeto anidado dentro del producto.
				ubicacion = (JSONObject) prod.get("ubicacion");
				almacen = (String) ubicacion.get("almacen");
				// Leemos el precio como número decimal.
				precio = (double) prod.get("precio");
				
				// Mostramos el producto solo si está en ese almacén y cuesta menos de 150.
				if(almacen.equals("Almacén 1") && precio<150) {
					System.out.println("nombre producto: "+prod.get("nombre_producto")+" "+prod.get("stock"));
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
