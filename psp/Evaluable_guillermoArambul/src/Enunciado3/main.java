package Enunciado3;

import java.util.Random;

public class main {

	public static void main(String[] args) {
		int[] numeros = new int[2000];
		Random rand = new Random();
		System.out.println("Array generando con 2000 números aleatorios entre 1 y 100");
		for(int i = 0; i<numeros.length; i++) {
			numeros[i] = rand.nextInt(101) + 1;
		}
		System.out.println("Repartiendo el array entre 4 hilos . . . ");
		buscar42 b1 = new buscar42(0,numeros);
		buscar42 b2 = new buscar42(1,numeros);
		buscar42 b3 = new buscar42(2,numeros);
		buscar42 b4 = new buscar42(3,numeros);
		
		Thread t1 = new Thread(b1);
		Thread t2 = new Thread(b2);
		Thread t3 = new Thread(b3);
		Thread t4 = new Thread(b4);
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
		
		try {
			t1.join();
			t2.join();
			t3.join();
			t4.join();
		}catch(Exception e) {
			
		}
		
		System.out.println("Hilo "+b1.getId()+" : "+b1.getSumador()+" veces el 42. Prim era en la posición "+b1.getPrimer42());
		System.out.println("Hilo "+b2.getId()+" : "+b2.getSumador()+" veces el 42. Prim era en la posición "+b2.getPrimer42());
		System.out.println("Hilo "+b3.getId()+" : "+b3.getSumador()+" veces el 42. Prim era en la posición "+b3.getPrimer42());
		System.out.println("Hilo "+b4.getId()+" : "+b4.getSumador()+" veces el 42. Prim era en la posición "+b4.getPrimer42());
		if(b1.getPrimer42()>0) {
		System.out.println("Primera posición global del 42: "+b1.getPrimer42());
		}else if(b2.getPrimer42()>0) {
			System.out.println("Primera posición global del 42: "+b2.getPrimer42());
		}else if(b3.getPrimer42()>0) {
			System.out.println("Primera posición global del 42: "+b3.getPrimer42());
		}else {
			System.out.println("Primera posición global del 42: "+b4.getPrimer42());
		}
	}

}
