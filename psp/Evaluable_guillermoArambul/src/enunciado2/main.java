package enunciado2;

public class main {

	public static void main(String[] args) {
		pizzero p1 = new pizzero(4,"Marco");
		pizzero p2 = new pizzero(6,"Lucía");
		pizzero p3 = new pizzero(3,"Paolo");
		
		Thread t1 = new Thread(p1);
		Thread t2 = new Thread(p2);
		Thread t3 = new Thread(p3);
		long inicio = System.currentTimeMillis();
		System.out.println("Pizzería abierta. Los pizzeros empiezan a trabajar. . .");
		t1.start();
		t2.start();
		t3.start();
		
		
		try {
			t1.join();
			t2.join();
			t3.join();
		}catch(Exception e) {
			
		}
		long fin = System.currentTimeMillis();
		System.out.println("===== RESUMEN DEL DÍA =====");
		System.out.println(p1.Nombre+ "ha preparado "+p1.getCantidadPizza()+" preparadas");
		System.out.println(p2.Nombre+ "ha preparado "+p2.getCantidadPizza()+" preparadas");
		System.out.println(p3.Nombre+ "ha preparado "+p3.getCantidadPizza()+" preparadas");
		int totalPizza = p1.getCantidadPizza()+p2.getCantidadPizza()+p3.getCantidadPizza();
		System.out.println("Total de pizzas de la pizzería: "+totalPizza);
		
		int cantidad = 0;
		String nombre = null;
		
		if(p1.getCantidadPizza()>p2.getCantidadPizza()) {
			if(p1.getCantidadPizza()>p3.getCantidadPizza()) {
			cantidad = p1.getCantidadPizza();
			nombre = p1.getNombre();
			}else {
				cantidad = p3.getCantidadPizza();
				nombre = p3.getNombre();
			}
		}else if(p2.getCantidadPizza()>p1.getCantidadPizza()) {
			if(p2.getCantidadPizza()>p3.getCantidadPizza()) {
				cantidad = p2.getCantidadPizza();
				nombre = p2.getNombre();
			}else {
				nombre = p3.getNombre();
				cantidad = p3.getCantidadPizza();
			}
		}else if(p3.getCantidadPizza()>p1.getCantidadPizza()){
			if(p3.getCantidadPizza()>p2.getCantidadPizza()) {
				nombre = p3.getNombre();

				cantidad = p3.getCantidadPizza();
			}else {
				nombre = p2.getNombre();
				cantidad = p2.getCantidadPizza();
			}
		}
		System.out.println("Pizzero que más pizza ha preparado: "+nombre+" ("+cantidad+")");
		System.out.println("Tiempo total del proceso: " + (fin-inicio)+" ms");

	}

}
