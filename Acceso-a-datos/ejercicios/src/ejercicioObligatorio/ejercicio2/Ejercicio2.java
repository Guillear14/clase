package ejercicio2;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Lee los platos de ficheros/Platos.json y los guarda en la colección
 * "platos" de la base de datos "Cocina".
 */
public class Ejercicio2 {

    // Lee platos JSON y los guarda en MongoDB.
    public static void main(String[] args) {
        try {
            // Leemos todo el texto del fichero.
            String contenido = new String(
                    Files.readAllBytes(Paths.get("ficheros/Platos.json")),
                    StandardCharsets.UTF_8);

            // Convertimos el texto en una lista JSON de platos.
            JsonArray platosJson = new JsonParser().parse(contenido).getAsJsonArray();

            // Convertimos cada plato al formato que MongoDB puede guardar.
            List<Document> documentos = new ArrayList<>();
            // Guardamos cada plato convertido en esta lista temporal.
            for (JsonElement plato : platosJson) {
                // Pasamos cada plato a texto JSON y luego al formato Document.
                documentos.add(Document.parse(plato.toString()));
            }

            // Guardamos todos los platos en MongoDB.
            try (MongoClient cliente = MongoClients.create("mongodb://localhost:27017")) {

                // Base de datos "Cocina" y colección "platos".
                MongoDatabase bd = cliente.getDatabase("Cocina");
                MongoCollection<Document> platos = bd.getCollection("platos");

                // Vaciamos la colección para no repetir los platos al ejecutar el programa otra vez.
                platos.drop();

                // Insertamos todos los platos juntos.
                platos.insertMany(documentos);

                System.out.println("Insertados " + documentos.size() + " platos en Cocina.platos");
            }
        } catch (Exception e) {
            // Mostramos los detalles si falla la lectura, el JSON o la conexión a MongoDB.
            e.printStackTrace();
        }
    }
}