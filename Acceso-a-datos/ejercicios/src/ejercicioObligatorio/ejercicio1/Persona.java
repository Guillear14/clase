package ejercicio1;

// Esta clase guarda los datos de una persona.
// Gson relaciona cada campo con una clave JSON del mismo nombre.
public class Persona {

    private String nombre;     // "nombre" en MongoDB
    private String apellidos;  // "apellidos" en MongoDB
    private int id_persona;    // "id_persona" en MongoDB
    private String City;       // "City" en MongoDB (con mayúscula, igual que en la base de datos)

    // Gson usa este constructor antes de copiar los datos a la persona.
    public Persona() { }

    // Constructor para crear una persona con todos sus datos.
    public Persona(String nombre, String apellidos, int id_persona, String City) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.id_persona = id_persona;
        this.City = City;
    }

    // Los getters permiten consultar los datos de la persona.
    public String getNombre()     { return nombre; }
    public String getApellidos()  { return apellidos; }
    public int getIdPersona()     { return id_persona; }
    public String getCity()       { return City; }

    // Los setters permiten cambiar los datos de la persona.
    public void setNombre(String nombre)       { this.nombre = nombre; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public void setIdPersona(int id_persona)   { this.id_persona = id_persona; }
    public void setCity(String City)           { this.City = City; }

    // Devuelve una descripción de la persona para mostrarla por consola.
    // Resume los datos de la persona en una línea de texto.
    @Override
    public String toString() {
        return "Persona [nombre=" + nombre + ", apellidos=" + apellidos
                + ", id_persona=" + id_persona + ", City=" + City + "]";
    }
}
