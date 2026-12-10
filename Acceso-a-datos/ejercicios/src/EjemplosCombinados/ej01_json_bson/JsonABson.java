package ej01_json_bson;

import org.bson.BsonBinaryWriter;
import org.bson.Document;
import org.bson.RawBsonDocument;
import org.bson.codecs.DocumentCodec;
import org.bson.codecs.EncoderContext;
import org.bson.io.BasicOutputBuffer;
import org.bson.json.JsonMode;
import org.bson.json.JsonWriterSettings;

/*
 * EJEMPLO 1: convertir datos entre JSON, Document y BSON.
 *
 * JSON es texto y BSON es un formato binario que usa MongoDB.
 * Este programa muestra cómo convertir los datos entre esos formatos.
 *
 * No hace falta iniciar MongoDB: las conversiones se hacen en este programa.
 */
public class JsonABson {

    // Convierte datos entre JSON, Document y BSON.
    public static void main(String[] args) {

        // PASO 1: preparamos un texto JSON para convertirlo en un Document.
        // Las barras antes de las comillas son necesarias dentro de un String de Java.
        String json = "{\"nombre\":\"MongoDB\",\"tipus\":\"base de dades\",\"conte\":1,"
                + "\"versions\":[\"v3.2\",\"v3.0\"],\"info\":{\"x\":203,\"i\":102}}";

        // Document.parse convierte el texto JSON en un objeto que Java puede usar.
        Document doc = Document.parse(json);

        // A partir de aquí trabajamos con los datos ya convertidos.
        // Mostramos el tipo de dato que Java ha creado para cada campo.
        System.out.println("versions -> " + doc.get("versions").getClass().getName()); // java.util.List   (es una lista)
        System.out.println("info     -> " + doc.get("info").getClass().getName());     // Document       (es un objeto dentro de otro)

        // PASO 2: leemos JSON extendido, que puede representar datos propios de MongoDB.
        // Las etiquetas $oid y $date indican un identificador y una fecha.
        String extendido = "{\"_id\":{\"$oid\":\"5c2a42221fe649ebdceacc05\"},"
                + "\"creat\":{\"$date\":\"2018-12-31T16:21:54Z\"}}";
        Document conTipos = Document.parse(extendido);

        // Comprobamos qué tipo de dato se creó para el identificador y la fecha.
        System.out.println("_id   -> " + conTipos.get("_id").getClass().getName());   // org.bson.types.ObjectId
        System.out.println("creat -> " + conTipos.get("creat").getClass().getName()); // java.util.Date

        // PASO 3: mostramos el mismo Document en tres formatos JSON.
        // STRICT es más estricto, RELAXED es más fácil de leer y SHELL se usa en MongoDB.
        System.out.println("\nSTRICT:\n"  + conTipos.toJson(JsonWriterSettings.builder().outputMode(JsonMode.STRICT).build()));
        System.out.println("RELAXED:\n" + conTipos.toJson(JsonWriterSettings.builder().outputMode(JsonMode.RELAXED).build()));
        System.out.println("SHELL:\n"   + conTipos.toJson(JsonWriterSettings.builder().outputMode(JsonMode.SHELL).build()));

        // PASO 4: convertimos el Document en bytes BSON.
        // El buffer guarda temporalmente los bytes que genera el codificador.
        BasicOutputBuffer buffer = new BasicOutputBuffer();
        new DocumentCodec().encode(new BsonBinaryWriter(buffer), doc, EncoderContext.builder().build());
        byte[] bytes = buffer.toByteArray(); // Obtenemos los bytes BSON generados.

        // Comparamos el tamaño del texto JSON con el tamaño de los bytes BSON.
        System.out.println("\nTamaño JSON: " + json.length() + " caracteres | BSON: " + bytes.length + " bytes");

        // PASO 5: volvemos a convertir los bytes BSON en un Document.
        Document recuperado = new RawBsonDocument(bytes).decode(new DocumentCodec());
        System.out.println("Recuperado desde BSON: " + recuperado.toJson());
    }
}
