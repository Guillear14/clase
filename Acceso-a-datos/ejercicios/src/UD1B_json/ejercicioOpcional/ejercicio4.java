package ejercicioOpcional;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

// Busca la menor cantidad de huevo indicada en las recetas y la multiplica por 3.
public class ejercicio4 {
	// Calcula la cantidad de huevos necesaria según las recetas.
	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		JSONObject coci;
		String ingre;
		// "numeroAnterior" guarda la menor cantidad encontrada hasta el momento.
		int numero = 0, numeroAnterior = 30;
		try {
			// Leemos la lista de platos y buscamos sus ingredientes.
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/cocina.json"));
			for(Object cociOBJ: array) {
				coci=(JSONObject) cociOBJ;
				// Revisamos los ingredientes de este plato.
				JSONArray ingredientes = (JSONArray) coci.get("ingredientes");
				for(Object ingreObj:ingredientes) {
					JSONObject nombre = (JSONObject) ingreObj;
					ingre = (String) nombre.get("nombre");
					if(ingre.equals("Huevo")) {
						// La cantidad viene escrita como texto, por ejemplo "2 unidades".
						String cantidad_String = (String) nombre.get("cantidad");
						// Tomamos el número del principio y lo convertimos a entero.
						String numeroTexto = cantidad_String.split(" ")[0];
						numero = Integer.parseInt(numeroTexto);
						// Guardamos el valor más pequeño encontrado.
						if(numero<numeroAnterior) {
							numeroAnterior = numero;
						}
					}
				}
			}
			// Mostramos la menor cantidad encontrada multiplicada por 3.
			System.out.println("la cantida de huevos es: "+numeroAnterior*3);
			}catch(FileNotFoundException e) {
				e.printStackTrace();
			}catch(IOException e) {
				e.printStackTrace();
			}catch (org.json.simple.parser.ParseException e) {
				e.printStackTrace();
			}
	}

}
