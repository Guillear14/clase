package ejemplo;
import java.util.List;

// Esta clase representa a un jugador y guarda sus datos.
// Gson usa los nombres de los campos para relacionarlos con las claves del JSON.
public class FootballPlayer {
	// Número de dorsal del jugador.
	private int dorsal;
	// Nombre del jugador; en el JSON se guarda con la clave "name".
	private String name;
	// Lista de posiciones en el campo (p. ej. "extremo derecho", "media punta").
	private List<String> demarcation;
	// Equipo al que pertenece el jugador.
	private String team;
	
	
	// Gson usa este constructor vacío al leer un jugador desde JSON.
	public FootballPlayer() {
		super();
	}

	// Constructor para crear un jugador con todos sus datos.
	// Atención: el nombre se asigna a sí mismo; debería usarse el parámetro "nombre".
	public FootballPlayer(int dorsal, String nombre, List<String> demarcation, String team) {
		super();
		this.dorsal = dorsal;
		this.name = name;
		this.demarcation = demarcation;
		this.team = team;
	}

	
	// Los getters permiten leer los datos y los setters permiten cambiarlos.
	public int getDorsal() {
		return dorsal;
	}
	public void setDorsal(int dorsal) {
		this.dorsal = dorsal;
	}
	public String getName() {
		return name;
	}
	public void setName(String nombre) {
		this.name = nombre;
	}
	public List<String> getDemarcation() {
		return demarcation;
	}
	public void setDemarcation(List<String> demarcation) {
		this.demarcation = demarcation;
	}
	public String getTeam() {
		return team;
	}
	public void setTeam(String team) {
		this.team = team;
	}

	// Devuelve una descripción del jugador cuando se imprime por consola.
	// Resume los datos del jugador en una línea de texto.
	@Override
	public String toString() {
		return "FootballPlayer [dorsal=" + dorsal + ", nombre=" + name + ", demarcation=" + demarcation + ", team="
				+ team + "]";
	}
	
	
}
