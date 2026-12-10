package mongo_con_json;

// Esta clase guarda los datos de un socio y permite que Gson los lea desde JSON.
public class Socio {
	// Nombre del socio.
	private String nombre;
	// Número de socio.
	private int Num_socio;
	// Gson usa este constructor vacío para crear el objeto antes de copiar los datos.
	public Socio() {
		super();
	}
	// Constructor para crear un socio con sus datos.
	// Atención: el número se asigna a sí mismo; debería usarse el parámetro "num_socio".
	public Socio(String nombre, int num_socio) {
		this.nombre = nombre;
		this.Num_socio = Num_socio;
	}
	
	// Estos métodos permiten consultar y cambiar los datos del socio.
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getNum_socio() {
		return Num_socio;
	}
	// Atención: aquí también se asigna el campo a sí mismo en vez de usar "num_socio".
	public void setNum_socio(int num_socio) {
		this.Num_socio = Num_socio;
	}
	
	// Devuelve una descripción del socio para mostrarla por consola.
	// Resume los datos del socio en una línea de texto.
	@Override
	public String toString() {
		return "Socio [nombre=" + nombre + ", num_socio=" + Num_socio + "]";
	}
}
