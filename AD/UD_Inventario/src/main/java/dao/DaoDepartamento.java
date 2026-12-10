package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import excepciones.BusinessException;
import jdbc.ConexionJdbc;
import pojos.Departamento;

public class DaoDepartamento extends DaoGenerico<Departamento, Integer> {
	
	@Override
	public void grabar(Departamento d) throws BusinessException{
		PreparedStatement pstm = null;
		String sql;
		ResultSet rs;
		Connection con = ConexionJdbc.getConnection();
		try {
			sql = "INSERT INTO departamento(nombre) values(?)";
			pstm= con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			pstm.setString(1, d.getNombre() );
			pstm.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
			throw new BusinessException("ERROR AL INSERTAR");
		}finally {
			ConexionJdbc.cerrar(pstm);
		}
	}
	
	@Override
	public void actualizar (Departamento d) throws BusinessException{
		
	}

}
