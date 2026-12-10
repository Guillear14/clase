package Enunciado4;
import java.util.Random;

class Corredores extends Thread {
	    private int id, posicion;
		long terminado, empezado, total;
	    
	    public Corredores(int id) {
	        this.id = id;
	    }
	    
	    

	    public long getId() {
			return id;
		}



		public void setId(int id) {
			this.id = id;
		}



		public int getPosicion() {
			return posicion;
		}



		public void setPosicion(int posicion) {
			this.posicion = posicion;
		}



		@Override
	    public void run() {
	        int distancia = 0;
	        Random rand = new Random();
	        empezado = System.currentTimeMillis();

	        while (distancia < 200) {
	            distancia += rand.nextInt(20) + 5;
	            System.out.println("Corredor " + id + ": " + distancia + " metros");
	            if (distancia >= 200) {
	                System.out.println("¡El corredor " + id + " ha llegado a la meta!");
	                terminado = System.currentTimeMillis();
	                total = terminado - empezado;
	                break;
	            }
	            try {
	                Thread.sleep(rand.nextInt(201) + 50);
	            } catch (InterruptedException e) {
	                System.out.println("corredor " + id + " interrumpido.");
	            }
	        }
	    }



		public long getTerminado() {
			return terminado;
		}



		public void setTerminado(long terminado) {
			this.terminado = terminado;
		}



		public long getEmpezado() {
			return empezado;
		}



		public void setEmpezado(long empezado) {
			this.empezado = empezado;
		}



		public long getTotal() {
			return total;
		}



		public void setTotal(long total) {
			this.total = total;
		}
	}