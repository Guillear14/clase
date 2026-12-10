import com.google.gson.Gson;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

import java.util.*;

import org.bson.Document;
import org.bson.conversions.Bson;

import java.io.*;

public class ejercicio1mongo {

	public static void main(String[] args) {
		MongoClient mongoCliente = MongoClients.create();
		Scanner sc = new Scanner(System.in);
		String ciudades,clienta = null;
		String cliente = null;
		Document clientes = null;
		int idodontologo, idcliente;
		Gson gson = new Gson();
		clientes c;
		int _id;
		String dni, nombre, apellidos, fecha_nacimiento, telefono, email, direccion, ciudad;
		try {
		MongoDatabase baseDatos = mongoCliente.getDatabase("clinica");
		MongoCollection<Document> colodontologos = baseDatos.getCollection("odontologos");
		MongoCollection<Document> colcitas = baseDatos.getCollection("citas");
		MongoCollection<Document> colclientes = baseDatos.getCollection("clientes");
		Bson bsonFilter;
		MongoCursor<Document> cursor;
		MongoCursor<Document> cursor2;
		MongoCursor<Document> cursor3;
		
		
		System.out.println("escribe en la ciudad en la que estas (Valencia, Alzira, Torrent)");
		ciudades = sc.nextLine();
		
		bsonFilter = Filters.eq("ciudad",ciudades);
		
		cursor = colodontologos.find(bsonFilter).iterator();
		
		while(cursor.hasNext()) {
			idodontologo = (int) cursor.next().get("_id");
			bsonFilter = Filters.eq("id_odontologo", idodontologo);
			cursor2 = colcitas.find(bsonFilter).iterator();
			while(cursor2.hasNext()) {
				idcliente = (int) cursor2.next().get("id_cliente");
				bsonFilter = Filters.eq("_id",idcliente);
				cursor3 = colclientes.find(bsonFilter).iterator();
				clienta = clienta+clientes.toString();
				if(clienta.contains("nullDocument")) {
				cliente = clienta.split("nullDocument")[0];
				}else {
					cliente = clienta.split("Document")[0];
				}
				_id = (int) cursor3.next().get("_id");
				dni = (String) cursor3.next().get("dni");
				nombre = (String) cursor3.next().get("nombre");
				apellidos = (String) cursor3.next().get("apellidos");
				fecha_nacimiento = (String) cursor3.next().get("fecha_nacimiento");
				telefono = (String) cursor3.next().get("telefono");
				email = (String) cursor3.next().get("email");
				direccion = (String) cursor3.next().get("direccion");
				ciudad = (String) cursor3.next().get("ciudad");
				c = new clientes(_id,dni,nombre,apellidos,fecha_nacimiento,telefono,email,direccion,ciudad);
				
				System.out.println(clientes.toJson());
				clienta = clienta+cliente;
			}
			
		}
		
		
		//clientess = gson.fromJson(cliente, clientes[].class);
		
		
		} catch (Exception e) {
            // Mostramos los detalles si ocurre un error.
            e.printStackTrace();
        } finally {
            // Cerramos la conexión aunque haya ocurrido un error.
            mongoCliente.close();
        }
		

	}

}
