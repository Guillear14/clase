package ej05_jsonsimple_mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import utilies.ConexionMongo;

import java.io.FileReader;
import java.io.IOException;

/*
 * EJEMPLO 5: leer un fichero JSON y guardar sus datos en MongoDB.
 *
 * Primero leemos el fichero con json-simple. Después convertimos sus datos
 * a Document, que es el formato que usa MongoDB.
 */
public class JsonSimpleAMongo {

    // Lee jugadores de un archivo y los guarda en MongoDB.
    public static void main(String[] args) {

        // Preparamos el lector que convierte texto JSON en datos.
        JSONParser parser = new JSONParser();

        // El fichero y la conexión se cierran automáticamente al salir del bloque.
        try (FileReader lector = new FileReader("ficheros/Jugador.JSON");
             MongoClient cliente = ConexionMongo.crearCliente()) {

            // PASO 1: leemos el fichero como un objeto JSON.
            JSONObject jugador = (JSONObject) parser.parse(lector);

            // PASO 2: convertimos los datos a texto JSON.
            String texto = jugador.toJSONString();

            // PASO 3: convertimos el texto al formato que usa MongoDB.
            Document doc = Document.parse(texto);

            // PASO 4: guardamos los datos en la colección "jugadores_fichero".
            MongoCollection<Document> col = cliente.getDatabase("combinados").getCollection("jugadores_fichero");
            col.insertOne(doc);
            System.out.println("Insertado desde fichero: " + doc.toJson());

        } catch (IOException e) {
            // El fichero no se pudo abrir o leer.
            System.out.println("Error de lectura: " + e.getMessage());
        } catch (org.json.simple.parser.ParseException e) {
            // El contenido del fichero no tiene un formato JSON válido.
            System.out.println("JSON no válido: " + e.getMessage());
        }
    }
}
