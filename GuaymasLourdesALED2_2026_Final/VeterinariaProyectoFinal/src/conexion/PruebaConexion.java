/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;
import java.sql.Connection;

import java.sql.SQLException;

/**
 *
 * @author guaym
 */
public class PruebaConexion {


    public static void main (String[] args){
        try (Connection con = ConexionVeterinaria.conectar();){
             System.out.println("Conexion exitosaaa");
            }catch (SQLException e){
               
          System.out.println("Error : "+ e.getMessage());
            }
    }
}

