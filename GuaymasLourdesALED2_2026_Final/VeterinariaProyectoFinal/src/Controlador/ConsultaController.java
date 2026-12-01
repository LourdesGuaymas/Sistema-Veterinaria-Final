package Controlador;

import Dao.ConsultaDao;
import com.veterinaria.model.Consulta;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ConsultaController {
    private final ConsultaDao dao;

    public ConsultaController() {
        this.dao = new ConsultaDao();
    }

    public String registrarConsulta(int idMascota, String fechaStr, String motivo, String diagnostico, String observaciones) {
        if (idMascota <= 0) {
            return "Seleccione una mascota válida.";
        }
        if (fechaStr == null || fechaStr.trim().isEmpty() ||
            motivo == null || motivo.trim().isEmpty() ||
            diagnostico == null || diagnostico.trim().isEmpty()) {
            return "Fecha, motivo y diagnóstico son obligatorios.";
        }

        LocalDate fecha;
        try {
            fecha = LocalDate.parse(fechaStr.trim());
        } catch (DateTimeParseException e) {
            return "La fecha debe tener el formato AAAA-MM-DD (ej. 2026-11-30).";
        }

        String obs = (observaciones != null) ? observaciones.trim() : "";
        Consulta c = new Consulta(idMascota, fecha, motivo.trim(), diagnostico.trim(), obs);
        return dao.insertar(c) ? "OK" : "Error al guardar la consulta en la base de datos.";
    }

    public List<Consulta> listarHistorial(int idMascota) {
        return dao.listarPorMascota(idMascota);
    }

    public String eliminarConsulta(int id) {
        if (id <= 0) {
            return "Seleccione una consulta para eliminar.";
        }
        return dao.eliminar(id) ? "OK" : "Error al eliminar la consulta.";
    }
}