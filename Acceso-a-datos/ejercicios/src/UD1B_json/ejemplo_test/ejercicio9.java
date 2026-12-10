package ejemplo_test;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

// Pide los datos de un producto nuevo y lo añade a productos.json.
public class ejercicio9 {

    // Pide un producto nuevo y guarda la lista actualizada.
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        JSONParser parse = new JSONParser();
        JSONArray productos = null;

        try {
            // Primero cargamos los productos que ya están guardados.
            try (FileReader lector = new FileReader("ficheros/productos.json")) {
                productos = (JSONArray) parse.parse(lector);
            }

            // Pedimos al usuario los datos del nuevo producto.
            System.out.print("Nombre del producto: ");
            String nombre = sc.nextLine().trim();

            System.out.print("Precio (ej: 19.99): ");
            // Aceptamos punto o coma para separar los decimales.
            double precio = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));

            System.out.print("Categorías (separadas por comas): ");
            JSONArray categorias = new JSONArray();
            // Separamos las categorías por comas y guardamos las que no están vacías.
            for (String c : sc.nextLine().split(",")) {
                if (!c.trim().isEmpty()) {
                    categorias.add(c.trim());
                }
            }

            System.out.print("Stock: ");
            long stock = Long.parseLong(sc.nextLine().trim());

            System.out.print("Almacén (ej: Almacén 1): ");
            String almacen = sc.nextLine().trim();

            System.out.print("Estantería (ej: Estantería A): ");
            String estanteria = sc.nextLine().trim();

            System.out.print("Pasillo (ej: Pasillo 1): ");
            String pasillo = sc.nextLine().trim();

            System.out.print("Tipo de producto (ej: Electrónica): ");
            String tipo = sc.nextLine().trim();

            // Guardamos los datos de ubicación dentro de un objeto, igual que en el JSON.
            JSONObject ubicacion = new JSONObject();
            ubicacion.put("almacen", almacen);
            ubicacion.put("estanteria", estanteria);
            ubicacion.put("pasillo", pasillo);

            // Creamos el producto usando los mismos nombres de campo que los demás.
            JSONObject nuevo = new JSONObject();
            nuevo.put("nombre_producto", nombre);
            nuevo.put("precio", precio);
            nuevo.put("categorias", categorias);
            nuevo.put("stock", stock);
            nuevo.put("ubicacion", ubicacion);
            nuevo.put("tipo_producto", tipo);

            // Añadimos el nuevo producto a la lista existente.
            productos.add(nuevo);

            // Guardamos todos los productos. Esto reemplaza el contenido anterior del fichero.
            try (FileWriter escritor = new FileWriter("ficheros/productos.json")) {
                escritor.write(productos.toJSONString());
            }

            System.out.println("Producto añadido correctamente. Total de productos: " + productos.size());

        } catch (NumberFormatException e) {
            // Precio o stock no son números válidos.
            System.out.println("Error: el precio y el stock deben ser números.");
        } catch (Exception e) {
            // Cualquier otro error (fichero no encontrado, JSON no válido...).
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
