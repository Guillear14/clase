package enunciado2;

public class pizzero implements Runnable {
	private int cantidadPizza = 0, cantidadPizzaTotal;
	String Nombre;
	
	

	public pizzero(int cantidadPizzaTotal, String nombre) {
		this.cantidadPizzaTotal = cantidadPizzaTotal;
		this.Nombre = nombre;
	}


	public int getCantidadPizza() {
		return cantidadPizza;
	}

	public void setCantidadPizza(int cantidadPizza) {
		this.cantidadPizza = cantidadPizza;
	}

	public int getCantidadPizzaTotal() {
		return cantidadPizzaTotal;
	}

	public void setCantidadPizzaTotal(int cantidadPizzaTotal) {
		this.cantidadPizzaTotal = cantidadPizzaTotal;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	@Override
	public void run() {
		for(int i = 0;i<cantidadPizzaTotal;i++) {
			cantidadPizza++;
			System.out.println(Nombre+": pizza "+cantidadPizza+" de "+cantidadPizzaTotal+" Preparadas");
		}
		System.out.println(Nombre+" ha terminado su trabajo");
	} 

}
