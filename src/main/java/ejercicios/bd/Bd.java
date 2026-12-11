package ejercicios.bd;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**Entrega conexiones a la base del cine. La configuracion se lee
 * una solaa vez, del fichero cine.properties de la raiz del proyecto 
 */

public final class Bd {

	private static final Properties CFG = new Properties();
	
	static {
		try(Reader r = Files.newBufferedReader(Path.of("cine.properties"),
				StandardCharsets.UTF_8)){
			CFG.load(r);
		}catch(IOException e) {
			throw new UncheckedIOException("No se pudo leer cine.properties",e);
		}
	}//Se ejeuta una sola vez y la JVM carga en memoria la clase Bd
	
	private Bd() {} //No se instancia solo tienen un metodo estatico 
	
	public static Connection conexion() throws SQLException {
		return DriverManager.getConnection(
				CFG.getProperty("bd.url").strip(),
				CFG.getProperty("bd.usuario").strip(),
				CFG.getProperty("bd.clave").strip());
	}
}
