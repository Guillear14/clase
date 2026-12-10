package ej03_pojo_gson_mongo;

import com.google.gson.Gson;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import pojos.Jugador;
import utilies.ConexionMongo;

import java.util.Arrays;

/*
 * EJEMPLO 3: guardar y leer un jugador usando Gson.
 *
 * Para guardar, pasamos de Jugador a JSON y después a MongoDB.
 * Para leer, hacemos el camino inverso hasta obtener otra vez un Jugador.
 *
 * Gson convierte entre objetos Java y texto JSON.
 */
public class PojoGsonMongo {

    // Guarda un jugador en MongoDB y luego lo recupera.
    public static void main(String[] args) {

        // Creamos la herramienta que convierte entre objetos Java y JSON.
        Gson gson = new Gson();

        // Creamos un jugador. Por ahora solo existe en el programa.
        Jugador tom = new Jugador("Tom", "masculino", Arrays.asList("fútbol", "lectura", "natación"));

        try (MongoClient cliente = ConexionMongo.crearCliente()) {

            // Abrimos la colección donde guardaremos los jugadores.
            MongoCollection<Document> col = cliente.getDatabase("combinados").getCollection("jugadores_gson");

            // ===== IDA =====
            String json = gson.toJson(tom);   // PASO A: convertimos el jugador a texto JSON.
            Document doc = Document.parse(json); // PASO B: convertimos el JSON al formato de MongoDB.
            col.insertOne(doc);                // PASO C: guardamos los datos.
            System.out.println("Insertado (JSON): " + json);

            // ===== VUELTA =====
            // Buscamos en la colección al jugador llamado Tom.
            Document leido = col.find(Filters.eq("nombre", "Tom")).first();
            String jsonLeido = leido.toJson();  // PASO D: convertimos los datos leídos a JSON.

            // PASO E: Gson convierte el JSON a Jugador. Los campos que no existen en Jugador se omiten.
            Jugador desdeMongo = gson.fromJson(jsonLeido, Jugador.class);
            System.out.println("POJO recuperado: " + desdeMongo);
        }
    }
}
