# Unidad 1

## Ejercicios

### Ejercicio 1 — JSON y BSON

En [`JsonABson.java`](./ej01_json_bson/JsonABson.java) está el ejemplo Maven `varios`, paquete `ej01_json_bson`. Convierte datos entre JSON y BSON. Usa `Document`, `DocumentCodec` y `RawBsonDocument`.

### Ejercicio 2 — Documentos JSON en MongoDB

En [`JsonAMongo.java`](./ej02_json_mongo/JsonAMongo.java) está el ejemplo Maven `varios`, paquete `ej02_json_mongo`. Guarda y consulta jugadores convertidos desde JSON. Usa `Document`, `MongoCollection`, `Filters` y `ConexionMongo`.

### Ejercicio 3 — POJO, Gson y MongoDB

En [`PojoGsonMongo.java`](./ej03_pojo_gson_mongo/PojoGsonMongo.java) está el ejemplo Maven `varios`, paquete `ej03_pojo_gson_mongo`. Guarda y recupera un jugador convertido con Gson. Usa `Document`, `MongoCollection`, `Filters` y el modelo `pojos.Jugador`.

### Ejercicio 4 — Importar un fichero JSON

En [`JsonSimpleAMongo.java`](./ej04_jsonsimple_mongo/JsonSimpleAMongo.java) está el ejemplo Maven `varios`, paquete `ej05_jsonsimple_mongo`. Lee un jugador JSON y lo inserta en MongoDB. Usa `JSONParser`, `JSONObject` y `Document`.
