package ejercicios.bd;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Ej07 {

	public static void main(String[] args) throws IOException, SQLException {
		Properties cfg = new Properties();
		
		try(Reader r = Files.newBufferedReader(Path.of("cine.properties"),
				StandardCharsets.UTF_8)){
			cfg.load(r);
		}
		String url = cfg.getProperty("bd.url").strip();
		String usuario = cfg.getProperty("bd.usuario").strip();
		String clave = cfg.getProperty("bd.clave").strip();
		
		System.out.println("URL:     "+ url);
		System.out.println("Usuario: "+ usuario);
		//Nunca se imprime funciona a manera de ejmplo 
		System.out.println("Clave   " + "*".repeat(clave.length()));
		
		try(Connection cn = DriverManager.getConnection(url, usuario, clave)){
			System.out.println("Conectado");
		}
		
	}

}
