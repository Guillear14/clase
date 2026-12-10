package ejercicioOpcional;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

// Muestra los platos que tienen "Tomate" entre sus ingredientes.
public class ejercicio2 {
	// Busca platos que incluyen tomate entre sus ingredientes.
	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		JSONObject coci, nombre;
		String ingre;
		try {
			// Leemos todos los platos del fichero.
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/cocina.json"));
			// Revisamos los ingredientes de cada plato.
			for(Object cociOBJ: array) {
				coci=(JSONObject) cociOBJ;
				// Lista de ingredientes del plato actual (cada uno es un objeto con "nombre").
				JSONArray ingredientes = (JSONArray) coci.get("ingredientes");
				// Buscamos el tomate dentro de esa lista.
				for(Object ingreObj:ingredientes) {
					nombre = (JSONObject) ingreObj;
					ingre = (String) nombre.get("nombre");
					// Si encontramos "Tomate", mostramos el plato y dejamos de buscar en ese plato.
					// Si el tomate aparece más de una vez, el nombre del plato se mostrará varias veces.
					if(ingre.equals("Tomate")) {
						System.out.println("los platos con totate son: "+coci.get("nombre"));
					}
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
