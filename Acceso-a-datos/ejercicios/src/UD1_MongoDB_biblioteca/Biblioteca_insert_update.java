import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Sorts;

// Ejercicios de MongoDB sobre libros, préstamos y socios de una biblioteca.
public class Biblioteca_insert_update {

    // Ejecuta consultas sobre libros, préstamos y socios.
    public static void main(String[] args) {

        // Conectamos con MongoDB en este ordenador.
        MongoClient mongoCliente = MongoClients.create();

        try {
            // Abrimos la base de datos y las colecciones que usaremos.
            MongoDatabase baseDatos = mongoCliente.getDatabase("biblioteca");
            MongoCollection<Document> colLibros = baseDatos.getCollection("Libros");
            MongoCollection<Document> colPrestamos = baseDatos.getCollection("Prestamos");
            MongoCollection<Document> colSocios = baseDatos.getCollection("Socios");
            MongoCursor<Document> cursor;

            // Variables que se reutilizan para hacer las búsquedas.
            Bson bsonFilter;          // Condición que deben cumplir los documentos.
            Document doc;
            Document dLibro;
            String cad;

            // Añadimos un libro de prueba solo si todavía no está guardado.
            bsonFilter = Filters.eq("isbn", "12345");
            if (colLibros.countDocuments(bsonFilter) == 0) {
                List<String> generos = new ArrayList<>();
                generos.add("aventura");
                generos.add("fantasia");
                generos.add("juvenil");

                Document libro = new Document("isbn", "12345")
                        .append("titulo", "el dia de la trilla")
                        .append("autor", new Document("nombre", "rebeca")
                                .append("apellido", "yarros")
                                .append("nacionalidad", "Americana"))
                        .append("editorial", "planeta")
                        .append("genero", generos)
                        .append("año_publicacion", 2026)
                        .append("paginas", 900);

                colLibros.insertOne(libro);
                System.out.println("Libro de prueba insertado.");
            } else {
                System.out.println("El libro de prueba ya existe, no se inserta de nuevo.");
            }

            // EJERCICIO 1: buscamos y mostramos el primer libro.
            Document primerLibro = colLibros.find().first();
            if (primerLibro != null) {
                System.out.println("Ej1 - isbn: " + primerLibro.get("isbn"));
                Document autor = (Document) primerLibro.get("autor");
                System.out.println("Ej1 - nombre del autor: " + autor.get("nombre"));
            }

            // EJERCICIO 2: mostramos el título de cada libro.
            System.out.println("\nEj2 - todos los títulos:");
            bsonFilter = new Document();
            cursor = colLibros.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej2 - " + doc.get("titulo"));
            }

            // EJERCICIO 3: mostramos todos los datos de cada socio.
            System.out.println("\nEj3 - lista de socios:");
            bsonFilter = new Document();
            cursor = colSocios.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej3 - " + doc.toJson());
            }

            // EJERCICIO 4: mostramos solo el nombre de cada socio.
            System.out.println("\nEj4 - nombres de socios:");
            bsonFilter = new Document();
            cursor = colSocios.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej4 - " + doc.get("Nombre"));
            }

            // EJERCICIO 5: buscamos los libros cuyo título sea "El Quijote".
            System.out.println("\nEj5 - libro El Quijote:");
            bsonFilter = Filters.eq("titulo", "El Quijote");
            cursor = colLibros.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej5 - " + doc.toJson());
            }

            // EJERCICIO 6: buscamos los préstamos que contienen dos libros.
            System.out.println("\nEj6 - préstamos con 2 libros:");
            bsonFilter = Filters.size("libro", 2);
            cursor = colPrestamos.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej6 - " + doc.toJson());
            }

            // EJERCICIO 7: mostramos los títulos de los libros escritos por Follet.
            System.out.println("\nEj7 - libros de Follet:");
            bsonFilter = Filters.eq("autor.apellido", "Follet");
            cursor = colLibros.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej7 - " + doc.get("titulo"));
            }

            // EJERCICIO 8: buscamos los préstamos que incluyen este ISBN.
            System.out.println("\nEj8 - préstamo del isbn 446854:");
            bsonFilter = Filters.eq("libro.isbn", "446854");
            cursor = colPrestamos.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej8 - " + doc.toJson());
            }

            // EJERCICIO 9: buscamos quién pidió el libro con ISBN 456779.
            // Primero buscamos el préstamo y después usamos el número para buscar al socio.
            System.out.println("\nEj9 - socios que tuvieron el libro 456779:");
            bsonFilter = Filters.eq("libro.isbn", "456779");
            cursor = colPrestamos.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = (Document) cursor.next().get("socio");
                cad = doc.getString("num_socio");
                int numSocio = Integer.parseInt(cad);

                bsonFilter = Filters.eq("Num_socio", numSocio);
                doc = colSocios.find(bsonFilter).first();
                if (doc != null) {
                    System.out.println("  Ej9 - " + doc.get("Nombre"));
                }
            }

            // EJERCICIO 10: libros publicados después de 2000 y con más de 500 páginas.
            System.out.println("\nEj10 - año > 2000 y más de 500 páginas:");
            bsonFilter = Filters.and(
                    Filters.gt("año_publicacion", 2000),
                    Filters.gt("paginas", 500));
            cursor = colLibros.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej10 - " + doc.get("titulo"));
            }

            // EJERCICIO 11: libros publicados entre 2010 y 2020, incluidos ambos años.
            System.out.println("\nEj11 - editados entre 2010 y 2020:");
            bsonFilter = Filters.and(
                    Filters.gte("año_publicacion", 2010),
                    Filters.lte("año_publicacion", 2020));
            cursor = colLibros.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej11 - " + doc.get("titulo"));
            }

            // EJERCICIO 12: buscamos los libros publicados por Debolsillo.
            System.out.println("\nEj12 - editorial Debolsillo:");
            bsonFilter = Filters.eq("editorial", "Debolsillo");
            cursor = colLibros.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej12 - " + doc.get("titulo"));
            }

            // EJERCICIO 13: buscamos el nombre del socio número 2.
            System.out.println("\nEj13 - socio 2:");
            bsonFilter = Filters.eq("Num_socio", 2);
            doc = colSocios.find(bsonFilter).first();
            if (doc != null) {
                System.out.println("  Ej13 - nombre: " + doc.get("Nombre"));
            }

            // EJERCICIO 14: mostramos título y autor de libros americanos o de Planeta.
            System.out.println("\nEj14 - americanos o editorial planeta (título y nombre autor):");
            bsonFilter = Filters.or(
                    Filters.eq("autor.nacionalidad", "Americana"),
                    Filters.eq("editorial", "planeta"));
            cursor = colLibros.find(bsonFilter)
                    .projection(Projections.fields(
                            Projections.include("titulo", "autor.nombre"),
                            Projections.excludeId())).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej14 - " + doc.toJson());
            }

            // EJERCICIO 15: mostramos los préstamos del socio 1.
            // En la colección Prestamos, su número está guardado como texto.
            System.out.println("\nEj15 - fecha de préstamo del socio 1:");
            bsonFilter = Filters.eq("socio.num_socio", "1");
            cursor = colPrestamos.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej15 - " + doc.get("fecha_prestamo"));
            }
            

            // EJERCICIO 16: buscamos libros publicados entre 1990 y 2000.
            System.out.println("\nEj16 - editados entre 1990 y 2000:");
            bsonFilter = Filters.and(
                    Filters.gte("año_publicacion", 1990),
                    Filters.lte("año_publicacion", 2000));
            cursor = colLibros.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej16 - " + doc.get("titulo"));
            }

            // EJERCICIO 17: mostramos los libros de Asimov ordenados por título.
            System.out.println("\nEj17 - libros de Asimov (ordenados por título):");
            bsonFilter = Filters.eq("autor.apellido", "Asimov");
            cursor = colLibros.find(bsonFilter)
                    .sort(Sorts.ascending("titulo")).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej17 - " + doc.get("titulo"));
            }

            // EJERCICIO 18: buscamos los socios que pidieron "Los pilares de la tierra".
            // Primero localizamos el libro para obtener su ISBN.
            bsonFilter = Filters.eq("titulo", "Los pilares de la tierra");
            dLibro = (Document) colLibros.find(bsonFilter).first();
            cad = dLibro.getString("isbn");
            // Usamos ese ISBN para encontrar los préstamos del libro.
            bsonFilter = Filters.eq("libro.isbn", cad);
            doc = (Document) colPrestamos.find(bsonFilter).first();
            System.out.println(" prestamo" + doc.toJson());
            cursor = colPrestamos.find(bsonFilter).iterator();
            while (cursor.hasNext()) {
                doc = (Document) cursor.next().get("socio");
                // Usamos el número del préstamo para buscar al socio.
                cad = (String) doc.get("num_socio");
                // Convertimos el número a entero porque así está guardado en Socios.
                Integer numero = Integer.parseInt(cad);
                bsonFilter = Filters.eq("Num_socio", numero);
                doc = (Document) colSocios.find(bsonFilter).first();
                System.out.println("E18 --Nombre socio: " + doc.get("Nombre"));
            }

            // EJERCICIO 19: mostramos los títulos de los libros prestados a Javier García.
            System.out.println("\nEj19 - libros prestados a Javier García:");
            // Primero buscamos el número de socio de Javier.
            bsonFilter = Filters.eq("Nombre", "Javier García");
            Document socioJavier = colSocios.find(bsonFilter).first();
            if (socioJavier != null) {
                String numJavier = String.valueOf(socioJavier.get("Num_socio"));
                bsonFilter = Filters.eq("socio.num_socio", numJavier);
                cursor = colPrestamos.find(bsonFilter).iterator();
                while (cursor.hasNext()) {
                    Document prestamo = cursor.next();
                    List<Document> librosDelPrestamo = (List<Document>) prestamo.get("libro");
                    // Cada préstamo puede incluir varios libros.
                    Iterator<Document> itLibros = librosDelPrestamo.iterator();
                    while (itLibros.hasNext()) {
                        Document lib = itLibros.next();
                        bsonFilter = Filters.eq("isbn", lib.getString("isbn"));
                        Document libroEncontrado = colLibros.find(bsonFilter).first();
                        if (libroEncontrado != null) {
                            System.out.println("  Ej19 - " + libroEncontrado.get("titulo"));
                        }
                    }
                }
            } else {
                System.out.println("  No existe ningún socio con ese nombre.");
            }

            // EJERCICIO 20: mostramos título y autor de los libros de Planeta, por año.
            System.out.println("\nEj20 - libros de planeta (por año):");
            bsonFilter = Filters.eq("editorial", "planeta");
            cursor = colLibros.find(bsonFilter)
                    .sort(Sorts.ascending("año_publicacion"))
                    .projection(Projections.fields(
                            Projections.include("titulo", "autor"),
                            Projections.excludeId())).iterator();
            while (cursor.hasNext()) {
                doc = cursor.next();
                System.out.println("  Ej20 - " + doc.toJson());
            }

            // EJERCICIO 21: mostramos solo el título y la editorial, ordenados por páginas.
            cursor = colLibros.find().projection(Projections.fields(Projections.include(
                    "titulo", "editorial", "páginas"),
                    Projections.excludeId())).sort(Sorts.descending("páginas")).iterator();
            while (cursor.hasNext()) {
                System.out.println("EJER21 libro: " + cursor.next().toJson());
            }

            // EJERCICIO 22: recorremos los préstamos para encontrar los títulos de sus libros.
            cursor = colPrestamos.find().iterator();
            while (cursor.hasNext()) {
                // Cada préstamo contiene una lista de libros.
                ArrayList lib = (ArrayList) cursor.next().get("libro");
                // Buscamos cada libro por su ISBN para mostrar sus datos.
                for (Object lib_1 : lib) {
                    doc = (Document) lib_1;
                    cad = (String) doc.get("isbn");
                    System.out.println("isbn: " + cad);
                    bsonFilter = Filters.eq("isbn", cad);
                    doc = (Document) colLibros.find(bsonFilter).first();
                    System.out.println("EJER 22: " + doc.toJson());
                }
            }
            cursor.close();

        } catch (Exception e) {
            // Mostramos los detalles si ocurre un error.
            e.printStackTrace();
        } finally {
            // Cerramos la conexión aunque haya ocurrido un error.
            mongoCliente.close();
        }
    }
}
