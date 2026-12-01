
package Dao;

import conexion.ConexionVeterinaria;
import com.veterinaria.model.Consulta;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDao {

    public boolean insertar(Consulta c) {
        String sql = "INSERT INTO consultas (id_mascota, fecha, motivo, diagnostico, observaciones) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionVeterinaria.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, c.getIdMascota());
            ps.setDate(2, Date.valueOf(c.getFecha()));
            ps.setString(3, c.getMotivo());
            ps.setString(4, c.getDiagnostico());
            ps.setString(5, c.getObservaciones());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Consulta> listarPorMascota(int idMascota) {
        List<Consulta> lista = new ArrayList<>();

        String sql = "SELECT id, id_mascota, fecha, motivo, diagnostico, observaciones FROM consultas WHERE id_mascota = ? ORDER BY fecha DESC, id DESC";

        try (Connection con = ConexionVeterinaria.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMascota);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Consulta c = new Consulta(
                        rs.getInt("id"),
                        rs.getInt("id_mascota"),
                        rs.getDate("fecha").toLocalDate(),
                        rs.getString("motivo"),
                        rs.getString("diagnostico"),
                        rs.getString("observaciones")
                    );

                    lista.add(c);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM consultas WHERE id = ?";

        try (Connection con = ConexionVeterinaria.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
