package ejemplo;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import com.google.gson.Gson;

// Crea una lista de jugadores, la convierte a JSON y la guarda en un fichero.
public class eje2_gson {
	// Convierte jugadores a JSON y guarda el resultado en un archivo.
	public static void main(String[] args) {
		// Creamos una lista con los datos de dos jugadores.
		// Arrays.asList permite recorrer la lista, pero no añadir ni quitar elementos.
		List <FootballPlayer> jugadores = Arrays.asList(new FootballPlayer(13,"pedri", Arrays.asList("extremo derecho", "media punta"),"barcelona"),new FootballPlayer(19,"Angel", Arrays.asList("delantero centro","delantero centro"),"Real Madrid"));
		// Gson convierte los jugadores en texto con formato JSON.
		String json = new Gson().toJson(jugadores);
		// Mostramos el JSON por consola para comprobarlo.
		System.out.println(json);
		// Guardamos el texto en un fichero. La carpeta "ficheros" debe existir.
		// Si no se puede escribir, se informa del error en el catch.
		try {
			// Abrimos el fichero para guardar el texto que acabamos de crear.
			FileWriter file = new FileWriter("ficheros/footballjson.json");
			file.write(json);
			// Nos aseguramos de que el texto pendiente se escriba en el fichero.
			// El fichero no se cierra aquí; normalmente se usaría try-with-resources.
			file.flush();
		}catch(IOException e) {
			// Mostramos los problemas que ocurran al guardar el fichero.
			e.printStackTrace();
		}
	}
}
