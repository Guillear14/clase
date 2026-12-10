package ejercicioOpcional;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

// Muestra los platos de tipo "Primero" y sus ingredientes.
public class ejercicio3 {
	// Muestra los platos de primero y sus ingredientes.
	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		JSONObject coci, ingre;
		String tipo;
		try {
			// Leemos la lista de platos del fichero.
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/cocina.json"));
			// Revisamos el tipo de cada plato.
			for(Object cociOBJ: array) {
				coci=(JSONObject) cociOBJ;
				// Tipo de plato (por ejemplo "Primero", "Segundo", "Postre").
				tipo = (String) coci.get("tipo");
				if(tipo.equals("Primero")) {
					System.out.println("el plato de primero es: "+coci.get("nombre"));
					// Recorremos los ingredientes del plato y mostramos su nombre.
					JSONArray ingredientes = (JSONArray) coci.get("ingredientes");
					// Cada ingrediente tiene su propio nombre.
					for(Object ingreObj:ingredientes) {
						ingre = (JSONObject) ingreObj;
						System.out.println("y los ingredientes son: "+ingre.get("nombre"));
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
