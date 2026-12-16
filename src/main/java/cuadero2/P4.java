/*Escribe un método que dé de baja un producto por su referencia y devuelva un booleano 
 * según si lo ha encontrado o no. Pruébalo con una referencia que exista y con una que no, 
 * y explica en uncomentario por qué el segundo caso no lanza ninguna excepción.
 */


package cuadero2;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class P4 {
	
	static void borrar(Statement st, String sql) throws SQLException {
		
		try {
			int filas = st.executeUpdate(sql);
			
			System.out.println(sql + "->" + filas
			+ "fila(s)");
		} catch (SQLException e) {
			System.out.println(sql + " -> [" + e.getSQLState() + "]");
			System.out.println("   " + e.getMessage().replace("\n", "\n    "));
		}
		
		/*boolean respuesta;
		if(filas > 0) {
			respuesta = true;
		}else {
			respuesta = false;
		}
		System.out.println("Producto encontrado? " + respuesta);
		return respuesta;
		*/
	}

	public static void main(String[] args)throws SQLException {
		
		try(Connection cn = Bd.conexionRodadura(); 
			Statement st = cn.createStatement()){
			//Producto ingresado en la base de datos
			borrar(st, "DELETE FROM producto WHERE id = 9"); //Existe el producto 
			borrar(st, "DELETE FROM producto WHERE id = 11"); //No existe el producto
		}

	}
	

}
