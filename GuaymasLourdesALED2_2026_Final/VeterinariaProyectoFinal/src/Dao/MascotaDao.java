/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import java.sql.*;
import conexion.ConexionVeterinaria;
import Modelo.Mascota;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;

/**
 *
 * @author guaym
 */
public class MascotaDao {
    public boolean insertar(Mascota m) {
        String sql = "INSERT INTO mascotas (nombre, especie, raza, nombre_dueno, telefono) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionVeterinaria.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getEspecie());
            ps.setString(3, m.getRaza());
            ps.setString(4, m.getNombreDueno());
            ps.setString(5, m.getTelefono());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public List<Mascota> listar() {
        List<Mascota> lista = new ArrayList<>();
        String sql = "SELECT * FROM mascotas";
        try (Connection con = ConexionVeterinaria.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Mascota m = new Mascota(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("especie"),
                    rs.getString("raza"),
                    rs.getString("nombre_dueno"),
                    rs.getString("telefono")
                );
                lista.add(m);
            }
        } catch (SQLException e) {
        }
        return lista;
    }

    public boolean actualizar(Mascota m) {
        String sql = "UPDATE mascotas SET nombre=?, especie=?, raza=?, nombre_dueno=?, telefono=? WHERE id=?";
        try (Connection con = ConexionVeterinaria.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getEspecie());
            ps.setString(3, m.getRaza());
            ps.setString(4, m.getNombreDueno());
            ps.setString(5, m.getTelefono());
            ps.setInt(6, m.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM mascotas WHERE id=?";
        try (Connection con = ConexionVeterinaria.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public List<Mascota> buscar(String criterio) {
        List<Mascota> lista = new ArrayList<>();
        String sql = "SELECT * FROM mascotas WHERE nombre LIKE ? OR nombre_dueno LIKE ?";
        try (Connection con = ConexionVeterinaria.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String filtro = "%" + criterio + "%";
            ps.setString(1, filtro);
            ps.setString(2, filtro);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Mascota m = new Mascota(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("especie"),
                    rs.getString("raza"),
                    rs.getString("nombre_dueno"),
                    rs.getString("telefono")
                );
                lista.add(m);
            }
        } catch (SQLException e) {
        }
        return lista;
    }
}
