package ejercicios.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Ej04 {
	
	static final String URL = "jdbc:postgresql://localhost:5432/cine";

	public static void main(String[] args) throws SQLException {
		//1. Cerrar a mano 
		Connection cn = DriverManager.getConnection(URL, "app_cine", "admin");
		System.out.println("Recien abierta, ¿cerrada? " + cn.isClosed());
		cn.close();
		System.out.println("Tras close(), ¿cerrada? " + cn.isClosed());
		
		try{
			cn.createStatement();
		} catch (SQLException e){
			System.out.println("Usarla despues:["+ e.getSQLState()+"]" + e.getMessage());
		}
		
		//2. que la cierre el try con resources 
		Connection guardada;
	
		try(Connection c2 = DriverManager.getConnection(URL, "app_cine", "admin")){
			guardada = c2;
			System.out.println("Dentro del try, ¿cerrada? " + c2.isClosed()); //.isClosed solo nos indica si alguien ha llamado a un close()
			System.out.println("¿La conexion sigue funcionando? " + c2.isValid(0)); //.isValid Si una conexion est funcionando de verdad
		}
	
		System.out.println("Fuera del try, ¿cerrada?" + guardada.isClosed());
		System.out.println("¿La conexion sigue funcionando? " + guardada.isValid(0));
	}

}
