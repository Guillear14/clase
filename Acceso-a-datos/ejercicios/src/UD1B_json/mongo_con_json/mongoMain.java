package mongo_con_json;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.bson.Document;
import org.bson.conversions.Bson;
import com.google.gson.Gson;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

// Busca un socio en MongoDB y convierte sus datos en un objeto Socio con Gson.
public class mongoMain {
	// Busca un socio y convierte sus datos en un objeto Java.
	public static void main(String[] args) {
		// Creamos el cliente conectado al servidor local por defecto (localhost:27017).
		MongoClient mongoCliente =MongoClients.create();
		// Seleccionamos la base de datos "biblioteca" y la colección "Socios".
		MongoDatabase baseDatos = mongoCliente.getDatabase("biblioteca");
		MongoCollection col_socios = baseDatos.getCollection("Socios");
		Gson gson = new Gson();
		// Filtro de búsqueda (se asigna más abajo).
		Bson filtro = null;
		Document docPersona = null;
		Socio socio = null;
		String persona = null;
		
		try {
			// Elegimos el socio cuyo campo "Nombre" contiene este valor.
			filtro = Filters.eq("Nombre","Javier Garcia");
			// Buscamos el primer documento que cumpla el filtro.
			docPersona =(Document) col_socios.find(filtro).first();
			// El documento contiene los datos que convertiremos a Socio.
			// Convertimos los datos encontrados a texto JSON.
			persona = docPersona.toJson();
			System.out.println(persona);
			// Gson convierte el texto JSON en un objeto Socio.
			// Los nombres de los campos deben coincidir para que Gson pueda copiar los datos.
			socio = gson.fromJson(persona, Socio.class);
			System.out.println("numero de socio: "+socio.getNum_socio());
		}catch(Exception e) {
			// Mostramos cualquier error que ocurra durante la búsqueda o la conversión.
			e.printStackTrace();
		}
	}
}
