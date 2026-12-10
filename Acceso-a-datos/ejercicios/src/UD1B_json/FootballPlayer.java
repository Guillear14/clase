import java.util.List;

// Esta clase guarda los datos básicos de un jugador de fútbol.
// Sus campos describen su dorsal, nombre, posiciones y equipo.
public class FootballPlayer {
	// Número que lleva el jugador en la camiseta.
	private int dorsal;
	// Nombre del jugador.
	private String nombre;
	// Posiciones en las que puede jugar.
	private List<String> demarcation;
	// Equipo al que pertenece.
	private String team;
	
	// Constructor vacío, útil para crear el jugador y rellenar sus datos después.
	public FootballPlayer() {
		super();
	}

	// Constructor para crear un jugador con todos sus datos.
	public FootballPlayer(int dorsal, String nombre, List<String> demarcation, String team) {
		this.dorsal = dorsal;
		this.nombre = nombre;
		this.demarcation = demarcation;
		this.team = team;
	}

	// Estos métodos permiten consultar o cambiar los datos del jugador.
	public int getDorsal() {
		return dorsal;
	}
	public void setDorsal(int dorsal) {
		this.dorsal = dorsal;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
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
	
	// El resto de métodos permite usar la clase desde otros programas.
}
