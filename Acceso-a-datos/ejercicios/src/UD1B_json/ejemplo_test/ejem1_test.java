package ejemplo_test;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.*;

// Lee del fichero un objeto JSON con "name", "age" y "messages".
public class ejem1_test {
	// Lee un objeto JSON y muestra los mensajes guardados.
	public static void main(String[] args){
		// Este lector convierte el texto del fichero en datos que Java puede usar.
		JSONParser parser = new JSONParser();
		JSONArray array;
		try {
			// El fichero empieza con {, así que leemos el resultado como un objeto JSON.
			JSONObject obj =  (JSONObject) parser.parse(new FileReader("ficheros/test.json"));
			// Leemos cada valor usando su clave. El nombre es texto y la edad es un número.
			String v_name = (String) obj.get("name");
			Long V_age = (Long) obj.get("age");
			System.out.println(v_name+" "+V_age);
			// "messages" contiene varios valores, por eso lo leemos como una lista.
			array = (JSONArray) obj.get("messages");
			for(Object msg:array) {
				System.out.println("mensaje: "+msg.toString());
			}
			// Cada excepción representa un posible problema al abrir o leer el fichero.
		}catch(FileNotFoundException e) {
			// El fichero no existe.
			e.printStackTrace();
		}catch(IOException e) {
			// Error de lectura.
			e.printStackTrace();
		}catch (org.json.simple.parser.ParseException e) {
			// El texto no es JSON válido.
			e.printStackTrace();
		}
		
	}
}
