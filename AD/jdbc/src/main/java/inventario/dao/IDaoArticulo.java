package inventario.dao;

import inventario.excepciones.ArticuloException;
import inventario.modelo.Articulo;
import inventario.modelo.Estado;

import java.sql.SQLException;

public interface IDaoArticulo {
    int insertar(Articulo articulo, String nombreDepartamento) throws SQLException, ArticuloException;
    void actualizarEstado(int idArticulo, Estado nuevoEstado) throws SQLException, ArticuloException;
    void darDeBaja(int idArticulo, int idUsuarioBaja) throws SQLException, ArticuloException;
    int retirarArticulosConFechaBaja() throws SQLException;
    Articulo buscarPorId(int idArticulo) throws SQLException;
}