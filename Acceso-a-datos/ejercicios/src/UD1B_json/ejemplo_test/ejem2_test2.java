package ejemplo_test;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

// Lee un objeto JSON, muestra su "id" y obtiene la lista llamada "pages".
public class ejem2_test2 {
	// Lee el identificador y las páginas guardadas en el archivo.
	public static void main(String[] args){
		// Preparamos el lector y las variables que guardarán los datos JSON.
		JSONParser parser = new JSONParser();
		String v_msg, v_name;
		JSONArray arrayPg, arrayRs;
		try {
			// Abrimos el fichero y convertimos su contenido en un objeto JSON.
			JSONObject obj =  (JSONObject) parser.parse(new FileReader("ficheros/test2.json"));
			// Buscamos y mostramos el valor asociado a la clave "id".
			System.out.println(obj.get("id"));
			// Dejamos una línea en blanco para que la salida sea más fácil de leer.
			System.out.println("");
			// Guardamos la lista "pages" para poder usarla después.
			arrayPg = (JSONArray) obj.get("pages");
			// Los catch indican qué ha fallado si no se pueden leer los datos.
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();
		}catch (org.json.simple.parser.ParseException e) {
			e.printStackTrace();
		}
	}
}
