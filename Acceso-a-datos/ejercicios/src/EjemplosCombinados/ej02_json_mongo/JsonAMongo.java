package ej02_json_mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import utilies.ConexionMongo;

import java.util.ArrayList;
import java.util.List;

/*
 * EJEMPLO 2: guardar datos JSON en MongoDB y volver a leerlos.
 *
 * Los datos pasan del texto JSON a Document, se guardan en una colección
 * y luego se leen de nuevo.
 *
 * MongoDB debe estar iniciado para ejecutar este ejemplo.
 */
public class JsonAMongo {

    // Evita un aviso porque la lista se obtiene como un tipo genérico.
    @SuppressWarnings("unchecked")
    // Guarda jugadores JSON en MongoDB y después los consulta.
    public static void main(String[] args) {

        // Este texto contiene una lista de dos jugadores en formato JSON.
        String jsonArray = "[{\"nombre\":\"Tom\",\"género\":\"masculino\",\"hobby\":[\"fútbol\",\"lectura\"]},"
                + " {\"nombre\":\"Ana\",\"género\":\"femenino\",\"hobby\":[\"natación\"]}]";

        // Document.parse espera un objeto, así que ponemos la lista dentro del campo "items".
        // Después obtenemos la lista desde ese campo.
        List<Document> documentos = (List<Document>) Document.parse("{\"items\":" + jsonArray + "}").get("items");
        // Esta lista será la que guardemos en la colección.

        // La conexión se cierra automáticamente al terminar este bloque.
        try (MongoClient cliente = ConexionMongo.crearCliente()) {

            // Abrimos la base de datos "combinados".
            MongoDatabase bd = cliente.getDatabase("combinados");

            // Abrimos la colección donde guardaremos los jugadores.
            MongoCollection<Document> col = bd.getCollection("jugadores_json");

            // Guardamos todos los jugadores. MongoDB añade un identificador a cada uno.
            col.insertMany(documentos);
            System.out.println("Insertados: " + documentos.size());

            // Buscamos el primer jugador llamado Tom.
            Document tom = col.find(Filters.eq("nombre", "Tom")).first();
            System.out.println("Tom en JSON: " + tom.toJson());

            // Leemos todos los jugadores y los guardamos en una lista.
            List<Document> todos = col.find().into(new ArrayList<Document>());
            for (Document d : todos) {          // recorremos la lista ficha a ficha
                System.out.println(d.toJson()); // y mostramos cada una en JSON
            }
        }
    }
}
