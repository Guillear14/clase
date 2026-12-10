package inventario.vista;

import inventario.dao.DaoArticulo;
import inventario.dao.IDaoArticulo;
import inventario.excepciones.ArticuloException;
import inventario.modelo.Articulo;
import inventario.modelo.Estado;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final IDaoArticulo dao = new DaoArticulo();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción: ");
            try {
                switch (opcion) {
                    case 1:
                        insertarArticulo();
                        break;
                    case 2:
                        actualizarEstado();
                        break;
                    case 3:
                        darDeBaja();
                        break;
                    case 4:
                        mantenimiento();
                        break;
                    case 5:
                        consultarArticulo();
                        break;
                    case 0:
                        System.out.println("¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (ArticuloException e) {
                System.out.println("ERROR: Operación no permitida: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("ERROR: Error de base de datos: " + e.getMessage());
                System.out.println("   SQLState: " + e.getSQLState() + " | Código: " + e.getErrorCode());
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== GESTIÓN DE ARTÍCULOS =====");
        System.out.println("1. Insertar artículo nuevo (b1)");
        System.out.println("2. Actualizar estado operativo/mantenimiento (b2)");
        System.out.println("3. Dar de baja (retirar) un artículo (b3)");
        System.out.println("4. Mantenimiento: retirar artículos con fecha de baja (b4)");
        System.out.println("5. Consultar un artículo");
        System.out.println("0. Salir");
    }
    private static void insertarArticulo() throws SQLException, ArticuloException {
        System.out.println("--- Nuevo artículo (se dará de alta como 'operativo' con fecha de hoy) ---");
        int modelo = leerEntero("Id del modelo: ");
        int espacio = leerEntero("Id del espacio: ");
        String numSerie = leerTexto("Número de serie: ");
        int usuarioAlta = leerEntero("Id del usuario que da de alta: ");
        String departamento = leerTexto("Nombre del departamento (ej. Informática): ");

        Articulo nuevo = new Articulo(numSerie, modelo, espacio, usuarioAlta, null);
        int id = dao.insertar(nuevo, departamento);

        System.out.println("OK: Artículo insertado con id " + id);
        System.out.println(dao.buscarPorId(id));
    }
    private static void actualizarEstado() throws SQLException, ArticuloException {
        int id = leerEntero("Id del artículo: ");
        String texto = leerTexto("Nuevo estado (operativo / mantenimiento): ");

        Estado nuevo = Estado.desdeTexto(texto);
        if (nuevo == null) {
            System.out.println("ERROR: Estado desconocido: " + texto);
            return;
        }
        dao.actualizarEstado(id, nuevo);
        System.out.println("OK: Estado actualizado.");
        System.out.println(dao.buscarPorId(id));
    }
    private static void darDeBaja() throws SQLException, ArticuloException {
        int id = leerEntero("Id del artículo a retirar: ");
        int usuario = leerEntero("Id del usuario que da de baja: ");
        dao.darDeBaja(id, usuario);
        System.out.println("OK: Artículo retirado.");
        System.out.println(dao.buscarPorId(id));
    }
    private static void mantenimiento() throws SQLException {
        int filas = dao.retirarArticulosConFechaBaja();
        System.out.println("OK: Mantenimiento hecho. Artículos pasados a 'retirado': " + filas);
    }
    private static void consultarArticulo() throws SQLException {
        int id = leerEntero("Id del artículo: ");
        Articulo a = dao.buscarPorId(id);
        System.out.println(a != null ? a : "No existe el artículo " + id);
    }
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Escribe un número entero.");
            }
        }
    }
    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }
}
