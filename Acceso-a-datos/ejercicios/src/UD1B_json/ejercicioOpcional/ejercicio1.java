package ejercicioOpcional;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

// Muestra los ingredientes del plato "Gazpacho", que se leen de cocina.json.
public class ejercicio1 {
	// Busca el Gazpacho y muestra sus ingredientes.
	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		JSONObject coci;
		String temp;
		try {
			// Leemos la lista de platos del fichero.
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/cocina.json"));
			// Buscamos el plato indicado.
			for(Object cociOBJ: array) {
				coci=(JSONObject) cociOBJ;
				// Cada elemento de la lista representa un plato.
				// Nombre del plato.
				temp = (String) coci.get("nombre");
				// Si es el Gazpacho, mostramos su lista de ingredientes completa.
				if(temp.equals("Gazpacho")) {
					System.out.println("nombre: "+coci.get("ingredientes"));
				}
			}
			}catch(FileNotFoundException e) {
				e.printStackTrace();
			}catch(IOException e) {
				e.printStackTrace();
			}catch (org.json.simple.parser.ParseException e) {
				e.printStackTrace();
			}
	}

}
