package inventario.modelo;

import java.time.LocalDate;


public class Articulo {

    private int idArticulo;
    private String numSerie;
    private Estado estado;
    private LocalDate fechaAlta;
    private LocalDate fechaBaja;
    private Integer usuarioAlta;
    private Integer usuarioBaja;
    private int modelo;
    private Integer departamento;
    private int espacio;
    private Integer dentroDe;
    private String observaciones;

    public Articulo() {
    }

   
    public Articulo(String numSerie, int modelo, int espacio, Integer usuarioAlta, Integer departamento) {
        this.numSerie = numSerie;
        this.modelo = modelo;
        this.espacio = espacio;
        this.usuarioAlta = usuarioAlta;
        this.departamento = departamento;
    }

    public int getIdArticulo() { return idArticulo; }
    public void setIdArticulo(int idArticulo) { this.idArticulo = idArticulo; }

    public String getNumSerie() { return numSerie; }
    public void setNumSerie(String numSerie) { this.numSerie = numSerie; }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }

    public LocalDate getFechaAlta() { return fechaAlta; }
    public void setFechaAlta(LocalDate fechaAlta) { this.fechaAlta = fechaAlta; }

    public LocalDate getFechaBaja() { return fechaBaja; }
    public void setFechaBaja(LocalDate fechaBaja) { this.fechaBaja = fechaBaja; }

    public Integer getUsuarioAlta() { return usuarioAlta; }
    public void setUsuarioAlta(Integer usuarioAlta) { this.usuarioAlta = usuarioAlta; }

    public Integer getUsuarioBaja() { return usuarioBaja; }
    public void setUsuarioBaja(Integer usuarioBaja) { this.usuarioBaja = usuarioBaja; }

    public int getModelo() { return modelo; }
    public void setModelo(int modelo) { this.modelo = modelo; }

    public Integer getDepartamento() { return departamento; }
    public void setDepartamento(Integer departamento) { this.departamento = departamento; }

    public int getEspacio() { return espacio; }
    public void setEspacio(int espacio) { this.espacio = espacio; }

    public Integer getDentroDe() { return dentroDe; }
    public void setDentroDe(Integer dentroDe) { this.dentroDe = dentroDe; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    @Override
    public String toString() {
        return "Articulo [id=" + idArticulo
                + ", numSerie=" + numSerie
                + ", estado=" + estado
                + ", fechaAlta=" + fechaAlta
                + ", fechaBaja=" + fechaBaja
                + ", usuarioAlta=" + usuarioAlta
                + ", usuarioBaja=" + usuarioBaja
                + ", modelo=" + modelo
                + ", departamento=" + departamento
                + ", espacio=" + espacio + "]";
    }
}
