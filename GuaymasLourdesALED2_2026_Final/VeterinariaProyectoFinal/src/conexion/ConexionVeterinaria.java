/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author guaym
 */
public class ConexionVeterinaria {
    
     private static final String URL =
            "jdbc:mysql://localhost:3306/veterinaria_bd";
    
    private static final String USUARIO = "root";
        private static final String CLAVE = "";
        public static Connection conectar() throws SQLException {
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
            }catch (ClassNotFoundException e){
                throw new SQLException(
                "No se encontro MYsql Conector/J", e);
            }
            return DriverManager.getConnection(
                    URL,
                    USUARIO,
                    CLAVE );
        }

}
