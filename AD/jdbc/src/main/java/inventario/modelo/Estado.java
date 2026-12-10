package inventario.modelo;


public enum Estado {

    OPERATIVO("operativo"),
    MANTENIMIENTO("mantenimiento"),
    RETIRADO("retirado");
	
    private final String texto;

    Estado(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }

    public static Estado desdeTexto(String texto) {
        if (texto == null) {
            return null;
        }
        for (Estado e : values()) {
            if (e.texto.equalsIgnoreCase(texto.trim())) {
                return e;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return texto;
    }
}
