package ejercicios.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Ej03 {
	
	static void intenta(String caso, String url, String usuario, String clave){
         try(Connection cn = DriverManager.getConnection(url, "user","contrasena" )){
			System.out.printf("%-18s conectado%n", caso);
		}catch (SQLException e) {
			String msg = e.getMessage().split("\n")[0];
			System.out.printf("%-18s [%s] %%n", caso, e.getSQLState(), msg);
		}
	}

	public static void main(String[] args) {
		String bien = "jdbc:postgresql://localhost:5432/cine";
		intenta("Todo correcto", bien, "app_cine", "admin");
		intenta("Puerto erroneo", "jdbc:postgresql://localhost:5433/cine", "app_cine", "admin");
		intenta("Base inexistente", "jdbc:postgresql://localhost:5432/cines", "app_cine", "admin");
		intenta("Clave erronea","jdbc:postgresql://localhost:5432/cines", "app_cine", "otra clave");
		intenta("Usuario inventado", "jdbc:postgresql://localhost:5432/cines", "app_cinema", "admin");
	}

}
