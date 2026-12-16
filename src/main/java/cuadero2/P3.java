/*Escribe un método que inserte un producto nuevo con una sentencia parametrizada y devuelva el id
 *  autogenerada que le ha puesto la base. Pruébalo insertando tres productos y mostrando
sus referencias.
//ToDO Crear una clase producto y un metodo para añadirlo
 */ 


package cuadero2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class P3 {

	public static void main(String[] args) throws SQLException{
		String sql = "INSERT INTO producto (referencia,nombre, tipo, precio)" + "VALUES(?,?,?,?)";
		
		try(Connection cn = Bd.conexionRodadura();
			PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
			
			//Producto numero uno, id: 8
			/*
			ps.setString(1, "DAM1234");
			ps.setString(2, "Luz colorines");
			ps.setString(3, "Luces");
			ps.setDouble(4, 9.0);
			ps.executeUpdate();
			*/
			
			//Producto numero dos, id: 9
			/*
			ps.setString(1, "DAM5678");
			ps.setString(2, "Casco Niña Bluey");
			ps.setString(3, "Seguridad");
			ps.setDouble(4, 15.0);
			ps.executeUpdate();
			*/
			
			//Producto numero tres, id: 10
			ps.setString(1, "DAM910");
			ps.setString(2, "Pegatinas Chulas");
			ps.setString(3, "Diseño");
			ps.setDouble(4, 4.5);
			ps.executeUpdate();
			
			try(ResultSet claves = ps.getGeneratedKeys()){
				claves.next(); //Esto se le hace para apuntar al producto
				
				int id = claves.getInt("id");
				System.out.println("El nuevo producto del id es: " + id);
			}
			
		}
		
	}

}
