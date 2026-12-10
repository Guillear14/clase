import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.google.gson.Gson;

public class ejercicio1json {

	public static void main(String[] args) {
		JSONParser parse = new JSONParser();
		// Esta variable guarda cada producto mientras recorremos la lista.
		JSONObject prod, prod2;
		try {
			// Abrimos el fichero y leemos la lista de productos.
			// El fichero es un array JSON de productos ([ {...}, {...} ]).
			JSONArray array = (JSONArray) parse.parse(new FileReader("ficheros/incidencias.json"));
			// Revisamos los productos uno por uno.
			for(Object prodObj: array) {
				prod=(JSONObject) prodObj;
				prod2 = (JSONObject) prod.get("tecnico");
				if(prod2.get("nombre").equals("Carlos") && prod2.get("apellidos").equals("Martinez Lopez") ) {
					System.out.println(prod);
				}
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
