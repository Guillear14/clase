package ejemplo;

import java.io.*;

import com.google.gson.Gson;

// Lee los jugadores de un fichero JSON y los convierte en objetos FootballPlayer.
public class footballPlayerFrom {

	// Lee un archivo JSON y muestra los jugadores recuperados.
	public static void main(String[] args) {
		File archivo = null;
		FileReader reader = null;
		BufferedReader buffer = null;
		// Aquí juntaremos todo el contenido del fichero en un solo texto.
		String linea, jsonAll = new String();
		FootballPlayer[] footballPlayers;
		try {
			// Abrimos el fichero para lectura.
			reader = new FileReader("ficheros/FootballPlay.json");
			buffer = new BufferedReader(reader);
			
			// Leemos cada línea y la añadimos al texto completo.
			// readLine devuelve null cuando ya no quedan más líneas.
			while((linea = buffer.readLine()) != null) {
				jsonAll = jsonAll+linea;
			}
			
			// Gson convierte el texto JSON en una lista de jugadores.
			Gson gson = new Gson();
			footballPlayers = gson.fromJson(jsonAll, FootballPlayer[].class);
			 
			// Mostramos los datos de cada jugador.
			for(FootballPlayer footballplayer: footballPlayers) {
				System.out.println("jugador"+footballplayer.toString()+" nombre: "+footballplayer.getName());
			}
		
		}catch(IOException e) {
			// Si el fichero no existe o no se puede leer, mostramos el error.
			e.printStackTrace();
		}
		// El lector debe cerrarse al terminar de usarlo.
		// Nota: reader y buffer no se cierran. Lo correcto sería cerrarlos en un finally.
	}

}
