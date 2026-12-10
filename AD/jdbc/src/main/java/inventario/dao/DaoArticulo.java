package inventario.dao;

import inventario.excepciones.ArticuloException;
import inventario.modelo.Articulo;
import inventario.modelo.Estado;
import inventario.util.ConexionBD;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;


public class DaoArticulo implements IDaoArticulo {

    // ======================================================================
    //  b1. INSERTAR UN ARTÍCULO NUEVO (Restricción 1)
    // ======================================================================
    @Override
    public int insertar(Articulo articulo, String nombreDepartamento) throws SQLException, ArticuloException {

        // --- Validaciones que no necesitan la BD ---
        if (articulo.getNumSerie() == null || articulo.getNumSerie().trim().isEmpty()) {
            throw new ArticuloException("El número de serie es obligatorio.");
        }
        if (articulo.getUsuarioAlta() == null) {
            throw new ArticuloException("El usuario de alta es obligatorio.");
        }
        if (nombreDepartamento == null || nombreDepartamento.trim().isEmpty()) {
            throw new ArticuloException("El departamento es obligatorio.");
        }

        // try-with-resources: la conexión se cierra sola aunque haya excepción
        try (Connection con = ConexionBD.getConexion()) {

            // TRANSACCIÓN (punto 10 de la UD2):
            // calculamos el nuevo id y lo insertamos "a la vez".
            // Si algo falla en medio, rollback y no queda nada a medias.
            con.setAutoCommit(false);
            try {
                // --- Validaciones contra la BD (claves ajenas) ---
                if (!existe(con, "SELECT 1 FROM modeloarticulo WHERE idmodeloarticulo = ?", articulo.getModelo())) {
                    throw new ArticuloException("No existe el modelo con id " + articulo.getModelo());
                }
                if (!existe(con, "SELECT 1 FROM espacio WHERE idespacio = ?", articulo.getEspacio())) {
                    throw new ArticuloException("No existe el espacio con id " + articulo.getEspacio());
                }
                if (!existe(con, "SELECT 1 FROM usuario WHERE idusuario = ?", articulo.getUsuarioAlta())) {
                    throw new ArticuloException("No existe el usuario con id " + articulo.getUsuarioAlta());
                }
                int idDepartamento = buscarIdDepartamento(con, nombreDepartamento);
                articulo.setDepartamento(idDepartamento);
                int nuevoId = siguienteIdArticulo(con);
                articulo.setIdArticulo(nuevoId);
                articulo.setEstado(Estado.OPERATIVO);
                articulo.setFechaAlta(LocalDate.now());

                String sql = "INSERT INTO articulo "
                        + "(idarticulo, numserie, estado, fechaalta, usuarioalta, modelo, departamento, espacio) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, articulo.getIdArticulo());
                    ps.setString(2, articulo.getNumSerie());
                    ps.setString(3, articulo.getEstado().getTexto());
                    ps.setDate(4, Date.valueOf(articulo.getFechaAlta()));  // LocalDate -> java.sql.Date
                    ps.setInt(5, articulo.getUsuarioAlta());
                    ps.setInt(6, articulo.getModelo());
                    ps.setInt(7, articulo.getDepartamento());
                    ps.setInt(8, articulo.getEspacio());
                    ps.executeUpdate();
                }

                con.commit();
                return nuevoId;

            } catch (SQLException | ArticuloException e) {
                con.rollback();
                throw e;
            }
        }
    }

    @Override
    public void actualizarEstado(int idArticulo, Estado nuevoEstado) throws SQLException, ArticuloException {

        if (nuevoEstado != Estado.OPERATIVO && nuevoEstado != Estado.MANTENIMIENTO) {
            throw new ArticuloException("Con esta operación solo se puede pasar a 'operativo' o 'mantenimiento'. "
                    + "Para retirar un artículo usa la baja.");
        }

        try (Connection con = ConexionBD.getConexion()) {

            Articulo actual = buscarPorId(con, idArticulo);

            if (actual == null) {
                throw new ArticuloException("No existe el artículo con id " + idArticulo);
            }
            if (actual.getEstado() == Estado.RETIRADO) {
                throw new ArticuloException("El artículo " + idArticulo
                        + " está retirado y ya no puede pasar a " + nuevoEstado + ".");
            }
            if (actual.getEstado() == nuevoEstado) {
                throw new ArticuloException("El artículo " + idArticulo + " ya está en estado " + nuevoEstado + ".");
            }

            String sql = "UPDATE articulo SET estado = ? "
                    + "WHERE idarticulo = ? AND (estado IS NULL OR estado <> ?)";

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, nuevoEstado.getTexto());
                ps.setInt(2, idArticulo);
                ps.setString(3, Estado.RETIRADO.getTexto());

                int filas = ps.executeUpdate();
                if (filas == 0) {
                    throw new ArticuloException("No se ha podido actualizar el artículo " + idArticulo + ".");
                }
            }
        }
    }

    @Override
    public void darDeBaja(int idArticulo, int idUsuarioBaja) throws SQLException, ArticuloException {

        try (Connection con = ConexionBD.getConexion()) {

            Articulo actual = buscarPorId(con, idArticulo);

            if (actual == null) {
                throw new ArticuloException("No existe el artículo con id " + idArticulo);
            }
            if (actual.getEstado() == Estado.RETIRADO) {
                throw new ArticuloException("El artículo " + idArticulo + " ya estaba retirado.");
            }
            if (!existe(con, "SELECT 1 FROM usuario WHERE idusuario = ?", idUsuarioBaja)) {
                throw new ArticuloException("No existe el usuario con id " + idUsuarioBaja);
            }

            String sql = "UPDATE articulo SET estado = ?, fechabaja = ?, usuariobaja = ? WHERE idarticulo = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, Estado.RETIRADO.getTexto());
                ps.setDate(2, Date.valueOf(LocalDate.now()));
                ps.setInt(3, idUsuarioBaja);
                ps.setInt(4, idArticulo);
                ps.executeUpdate();
            }
        }
    }
    @Override
    public int retirarArticulosConFechaBaja() throws SQLException {

        String sql = "UPDATE articulo SET estado = ? "
                + "WHERE fechabaja IS NOT NULL AND (estado IS NULL OR estado <> ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, Estado.RETIRADO.getTexto());
            ps.setString(2, Estado.RETIRADO.getTexto());
            return ps.executeUpdate();
        }
    }
    @Override
    public Articulo buscarPorId(int idArticulo) throws SQLException {
        try (Connection con = ConexionBD.getConexion()) {
            return buscarPorId(con, idArticulo);
        }
    }


    /** Busca un artículo usando una conexión ya abierta. */
    private Articulo buscarPorId(Connection con, int idArticulo) throws SQLException {
        String sql = "SELECT * FROM articulo WHERE idarticulo = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idArticulo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return filaAArticulo(rs);
                }
                return null;
            }
        }
    }

    /** Convierte la fila actual del ResultSet en un objeto Articulo (ResultSet -> POJO). */
    private Articulo filaAArticulo(ResultSet rs) throws SQLException {
        Articulo a = new Articulo();
        a.setIdArticulo(rs.getInt("idarticulo"));
        a.setNumSerie(rs.getString("numserie"));
        a.setEstado(Estado.desdeTexto(rs.getString("estado")));

        Date fAlta = rs.getDate("fechaalta");
        a.setFechaAlta(fAlta != null ? fAlta.toLocalDate() : null);
        Date fBaja = rs.getDate("fechabaja");
        a.setFechaBaja(fBaja != null ? fBaja.toLocalDate() : null);
        a.setUsuarioAlta(rs.getObject("usuarioalta", Integer.class));
        a.setUsuarioBaja(rs.getObject("usuariobaja", Integer.class));
        a.setModelo(rs.getInt("modelo"));
        a.setDepartamento(rs.getObject("departamento", Integer.class));
        a.setEspacio(rs.getInt("espacio"));
        a.setDentroDe(rs.getObject("dentrode", Integer.class));
        a.setObservaciones(rs.getString("observaciones"));
        return a;
    }

    private boolean existe(Connection con, String sql, int id) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private int buscarIdDepartamento(Connection con, String nombre) throws SQLException, ArticuloException {
        String sql = "SELECT iddepartamento FROM departamento WHERE nombre = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("iddepartamento");
                }
            }
        }
        throw new ArticuloException("No existe el departamento '" + nombre + "'.");
    }

    private int siguienteIdArticulo(Connection con) throws SQLException {
        String sql = "SELECT COALESCE(MAX(idarticulo), 0) + 1 FROM articulo";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }
}
