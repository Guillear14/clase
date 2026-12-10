package Enunciado3;

public class buscar42 implements Runnable {
	int id, sumador = 0, primer42;
	int[] array;
	

	public buscar42(int id, int[] array) {
		this.id = id;
		this.array = array;
	}


	


	public int getSumador() {
		return sumador;
	}





	public void setSumador(int sumador) {
		this.sumador = sumador;
	}





	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public int getPrimer42() {
		return primer42;
	}


	public void setPrimer42(int primer42) {
		this.primer42 = primer42;
	}


	public int[] getArray() {
		return array;
	}


	public void setArray(int[] array) {
		this.array = array;
	}


	@Override
	public void run() {
		if(id == 0) {
			// Recorre las 25 primeras posiciones (del 0 al 24)
			for(int i = 0; i<500;i++) {if(array[i] == 42) {
				sumador++;
				if(sumador == 1) {
					primer42 = i;
				}
				}
			}
		}else if(id==1) {
			for(int i = 0; i<500;i++) {
				if(array[(i+500)] == 42) {
					sumador++;
					if(sumador == 1) {
						primer42 = i+500;
					}
					}
			}
		}else if (id ==2) {
			for(int i = 0; i<500;i++) {
				if(array[(i+1000)] == 42) {
					sumador++;
					if(sumador == 1) {
						primer42 = i+1000;
					}
					}
			}
		}else {
			for(int i = 0; i<500;i++) {
				if(array[(i+1500)] == 42) {
				sumador++;
				if(sumador == 1) {
					primer42 = i+1500;
				}
				}
			// Fin de la vuelta
			}
		// Fin del bloque de comprobación de cuartos
		}
	}

}
