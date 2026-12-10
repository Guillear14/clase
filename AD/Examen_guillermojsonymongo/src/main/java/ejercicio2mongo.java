import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.google.gson.Gson;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;

public class ejercicio2mongo {

	public static void main(String[] args) {
		MongoClient mongoCliente = MongoClients.create();
		Scanner sc = new Scanner(System.in);
		Gson gson = new Gson();
		
		try {
			MongoDatabase baseDatos = mongoCliente.getDatabase("clinica");
			MongoCollection<Document> colcitas = baseDatos.getCollection("citas");
			Bson bsonFilter;
			MongoCursor<Document> cursor;
			
			List<Object> generos = new ArrayList<>();
			generos.add("descripcion");
            generos.add("blanqueamiento dental");
            generos.add("gravedad");
            generos.add(1);

            Document cita = new Document("_id", 1017)
                    .append("id_odontologo", 3)
                    .append("id_cliente", 107)
                    .append("fecha_cita", "2026-12-01")
                    .append("hora_cita", "10:30")
                    .append("estado", "PENDIENTE")
                    .append("tratamientos", generos);

            colcitas.insertOne(cita);
            System.out.println("insertado.");
		
		
	} catch (Exception e) {
        // Mostramos los detalles si ocurre un error.
        e.printStackTrace();
    } finally {
        // Cerramos la conexión aunque haya ocurrido un error.
        mongoCliente.close();
    }

	}

}
