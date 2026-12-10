import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.Scanner;

import javax.sql.DataSource;

import org.apache.commons.dbcp.BasicDataSourceFactory;

public class ejercicio1jdbc {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Objetos que permiten comunicarse con la base de datos.
		Connection con = null;
		Statement stmt = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		DataSource ds;
		Properties propiedades = new Properties();
		String sql;
		int vidpedido, vidproducto = 0,vcantidad = 0,  stock = 0;
		double vpreciounitario = 0.0, total = 0.0;
		try {
			// Leemos del fichero los datos necesarios para conectarnos a la base de datos.
			propiedades.load(new FileInputStream("configuracion\\propiedadesExamen"));
			// Creamos el objeto que administra las conexiones a la base de datos.
			ds = BasicDataSourceFactory.createDataSource(propiedades);
			con = ds.getConnection();
			
			System.out.println("cual es el indentificador del pedido");
			vidpedido = sc.nextInt();
			
			sql="Select id_pedido, estado FROM pedidos where id_pedido=?";
			pstmt  = con.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			pstmt.setInt(1,vidpedido);
			ResultSet rss2 = pstmt.executeQuery();
			if(rss2.first() && rss2.getInt(1)!=0) {
				
					System.out.println("el identificador del pedido existe");
				
			}else System.out.println("id no existente");
			
			System.out.println("cual es el identificador de producto");
			vidproducto = sc.nextInt();
			
			sql="Select id_producto, stock FROM productos where id_producto=?";
			pstmt  = con.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			pstmt.setInt(1,vidproducto);
			ResultSet rss3 = pstmt.executeQuery();
			if(rss3.first() && rss3.getInt(1)!=0) {
				System.out.println("el identificador del pedido existe");
			}else System.out.println("id no existente");
			
			
			System.out.println("cual es la cantidad");
			vcantidad = sc.nextInt();
			if(vcantidad<=0) {
				System.out.println("la cantidad debe ser mayor a 0");
			}else {
			sql="Select stock FROM productos where id_producto=?";
			pstmt  = con.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			pstmt.setInt(1,vidproducto);
			ResultSet rss4 = pstmt.executeQuery();
			if(rss4.first() && rss4.getInt(1)!=0) {
				System.out.println("el identificador del pedido existe");
			}else System.out.println("id no existente");
			}
			sql="Select precio, stock FROM productos where id_producto=?";
			pstmt  = con.prepareStatement(sql);
			pstmt.setInt(1,vidproducto);
			ResultSet rsKm = pstmt.executeQuery();
			if (rsKm.next()) {
				vpreciounitario = rsKm.getInt(1);
				stock = rsKm.getInt(2);
			}
			
			
			sql="insert into detalle_pedido(id_pedido, id_producto, cantidad, precio_unitario) VALUES(?,?,?,?)";
			pstmt  = con.prepareStatement(sql);
			pstmt.setInt(1,vidpedido);
			pstmt.setInt(2,vidproducto);
			pstmt.setInt(3,vcantidad);
			pstmt.setDouble(4, vpreciounitario);
			pstmt.executeUpdate();
			
			sql = "update productos set stock=? where id_producto=?";
			pstmt  = con.prepareStatement(sql);
			stock = stock-vcantidad;
			pstmt.setInt(1, stock);
			pstmt.setInt(2, vidproducto);
			
			
			sql="Select total FROM pedidos where id_pedido=?";
			pstmt  = con.prepareStatement(sql);
			pstmt.setInt(1,vidproducto);
			ResultSet rss = pstmt.executeQuery();
			if (rsKm.next()) {
				total = rss.getInt(1);
				total = total + (vcantidad*vpreciounitario);
			}
			
			sql = "update pedidos set total=? where vidpedido=?";
			pstmt  = con.prepareStatement(sql);
			pstmt.setDouble(1, total);
			pstmt.setInt(2, vidproducto);
			
			
			System.out.println("insertado");
			
		
			
		}catch(SQLException e) {
			// Mostramos los errores de la base de datos.
			e.printStackTrace();
		}catch(FileNotFoundException e) {
			// No se encontró el fichero de configuración.
			e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
		}catch(Exception e) {
			e.printStackTrace();
		}finally{
			// Cerramos la conexión si todavía está abierta.
			try {
				if(con!=null && !con.isClosed()) con.close();
			}catch(SQLException e){
				e.printStackTrace();	
			}
		}
	}
}
