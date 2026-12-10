package ejercicio1;

import com.google.gson.Gson;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;

import java.util.ArrayList;

// Busca las personas de London, las guarda en una lista y las muestra por consola.
public class Ejercicio1 {

    // Busca en MongoDB las personas que viven en London.
    public static void main(String[] args) {

        // Aquí guardaremos las personas encontradas.
        ArrayList<Persona> personas = new ArrayList<>();

        // Gson convierte los datos de MongoDB en objetos Persona.
        Gson gson = new Gson();

        // Abrimos la conexión; se cerrará automáticamente al terminar este bloque.
        try (MongoClient cliente = MongoClients.create("mongodb://localhost:27017")) {

            // Base de datos "Concesionari" y colección "Personas".
            MongoDatabase bd = cliente.getDatabase("Concesionari");
            MongoCollection<Document> coleccion = bd.getCollection("Personas");

            // Obtenemos solo las personas cuya ciudad sea London.
            for (Document doc : coleccion.find(Filters.eq("City", "London"))) {
                // Convertimos los datos encontrados en un objeto Persona.
                // Los campos que no están en Persona, como _id, se ignoran.
                Persona persona = gson.fromJson(doc.toJson(), Persona.class);
                personas.add(persona);
            }
        }

        // Mostramos todas las personas que encontramos.
        for (Persona persona : personas) {
            System.out.println(persona);
        }
    }
}
