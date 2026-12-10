package pojos;

import com.google.gson.annotations.SerializedName;
import org.bson.codecs.pojo.annotations.BsonProperty;

import java.util.ArrayList;
import java.util.List;

/*
 * Esta clase guarda los datos de un jugador: nombre, género y aficiones.
 *
 * Las anotaciones indican a Gson y MongoDB que el campo "genero" debe guardarse
 * con la clave "género".
 */
public class Jugador {

    // Nombre del jugador. Ejemplo: "Tom".
    private String nombre;

    // En JSON, este campo usa la clave "género".
    @SerializedName("género")
    private String genero;

    // Lista de aficiones. Ejemplo: ["fútbol", "lectura"].
    // La lista empieza vacía para que esté lista para guardar aficiones.
    private List<String> hobby = new ArrayList<String>();

    // Gson y MongoDB usan este constructor para crear el objeto antes de copiar los datos.
    public Jugador() { }

    // Constructor para crear un jugador con sus datos.
    public Jugador(String nombre, String genero, List<String> hobby) {
        this.nombre = nombre;   // Guardamos el nombre recibido en el jugador.
        this.genero = genero;
        this.hobby = hobby;
    }

    // Los getters permiten consultar los datos del jugador.
    public String getNombre() { return nombre; }

    // Los setters permiten cambiar los datos del jugador.
    public void setNombre(String nombre) { this.nombre = nombre; }

    // Esta anotación indica el nombre del campo que se usará en MongoDB.
    @BsonProperty("género")
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public List<String> getHobby() { return hobby; }
    public void setHobby(List<String> hobby) { this.hobby = hobby; }

    // Devuelve una descripción del jugador para mostrarla por consola.
    // Resume los datos del jugador en una línea de texto.
    @Override
    public String toString() {
        return "Jugador [nombre=" + nombre + ", género=" + genero + ", hobby=" + hobby + "]";
    }
}
