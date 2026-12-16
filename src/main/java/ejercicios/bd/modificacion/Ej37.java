package ejercicios.bd.modificacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import ejercicios.bd.Bd;

public class Ej37 {

	public static void main(String[] args) throws SQLException{
		String sql = "INSERT INTO cliente (dni, nombre, apellidos, correo)" + "VALUES (?,?,?,?)"; //Estos huecos se rellenan con el setString mas abajo
		try (Connection cn = Bd.conexion();//Este es el metodo de la clase Bd
				PreparedStatement ps = cn.prepareStatement(sql)) { //se le envia el objeto cn a ps para que ambos se cierren solos al terminar el bloque
			//Asignacion de parametros
			ps.setString(1,"77777777B");
			ps.setString(2, "Marta");
			ps.setString(3,"Ruiz Sanz");
			ps.setString(4, "marta.ruiz@correo.es");
			// no executeQuery: no devuleve filas
			int filas = ps.executeUpdate();
			System.out.println("Filas insertadaas: "+ filas);
		}

	}

}
