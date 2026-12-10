package interfaz;

import java.util.Scanner;

import dao.DaoDepartamento;
import jdbc.ConexionJdbc;
import pojos.Departamento;

public class Insertar_Departamento {

	public static void main(String[] args) {
		ConexionJdbc conJdbc = null;
		Departamento dep = null;
		DaoDepartamento daoDepartamento = null;
		String nombre = null;
		Scanner sc = new Scanner(System.in);
		System.out.println("Nombre del departamento");
		nombre = sc.nextLine();
		try {
			conJdbc = new ConexionJdbc("Configuracion/PropiedadesInventario");
			conJdbc.conectar();
			dep = new Departamento(null,nombre);
			daoDepartamento = new DaoDepartamento();
			daoDepartamento.grabar(dep);
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			conJdbc.desconectar();
		}

	}

}
