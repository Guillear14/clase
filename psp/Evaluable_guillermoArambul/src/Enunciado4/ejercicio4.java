package Enunciado4;

public class ejercicio4 {
	public class ejercicio3 {
	    public static void main(String[] args) {
	    	Corredores c1 = new Corredores(1);
	    	Corredores c2 = new Corredores(2);
	    	Corredores c3 = new Corredores(3);
	    	Corredores c4 = new Corredores(4);
	    	Corredores c5 = new Corredores(5);
	    	Corredores c6 = new Corredores(6);
	    	
	    	c1.start();
	    	c2.start();
	    	c3.start();
	    	c4.start();
	    	c5.start();
	    	c6.start();
	    	
	    	try {
	    	c1.join();
	    	c2.join();
	    	c3.join();
	    	c4.join();
	    	c5.join();
	    	c6.join();
	    	}catch(Exception E) {}
	    	
	    	System.out.println("el primer participante con id: "+c1.getId()+" con una marca de "+c1.getTotal() +" ms");
	    	System.out.println("el segundo participante con id: "+c2.getId()+" con una marca de "+c2.getTotal()+" ms");
	    	System.out.println("el tercer participante con id: "+c3.getId()+" con una marca de "+c3.getTotal()+" ms");
	    	System.out.println("el cuarto participante con id: "+c4.getId()+" con una marca de "+c4.getTotal()+" ms");
	    	System.out.println("el quinto participante con id: "+c5.getId()+" con una marca de "+c5.getTotal()+" ms");
	    	System.out.println("el sexto participante con id: "+c6.getId()+" con una marca de "+c6.getTotal()+" ms");
	    }
	}
}
