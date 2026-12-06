package ejercicios.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Ej05 {
	//Declarar la constante
	static final String URL = "jdbc:postgresql://localhost:5432/cine";
	
	static int conexionesAbiertas(Connection cn)throws SQLException{
		String sql = "SELECT count(*) FROM pg_stat_activity \n"
				+ "WHERE usename = 'app_cine'";
		try(Statement st = cn.createStatement(); //Crea el canal para enviar la secuencia SQL 
			ResultSet rs = st.executeQuery(sql)){//Ejecura el SELECT y obtiene una tabla de resultados, que empieza antes de la primera fila
			rs.next();//Mueve el cursor de la lectura a la primera linea 
			return rs.getInt(1);//lee el entero de la primera columna 
		} 
	}
	
	public static void main(String[] args) throws SQLException, InterruptedException{
		try (Connection testigo = DriverManager.getConnection(URL, "app_cine", "admin")){
			System.out.println("Al empezar: " + conexionesAbiertas(testigo) + " conexion(es)");
			
			List<Connection> olvidadas = new ArrayList<>();
			for(int i = 0; i < 5; i++) {
				//Se abren y no se cierran: cada una es un proceso en el servidor 
				olvidadas.add(DriverManager.getConnection(URL, "app_cine", "admin"));
			}
			Thread.sleep(60_000);
			System.out.println("Tras abirir 5 sin cerrar: " + conexionesAbiertas(testigo));
			
			for(Connection c: olvidadas) c.close();
			System.out.println("Tras cerrarlas: " + conexionesAbiertas(testigo));
		}
		
	}

}
