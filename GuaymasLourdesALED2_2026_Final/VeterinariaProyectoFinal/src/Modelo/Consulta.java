package com.veterinaria.model;

import java.time.LocalDate;

public class Consulta {
    private int id;
    private int idMascota;
    private LocalDate fecha;
    private String motivo;
    private String diagnostico;
    private String observaciones;

    public Consulta() {
    }

    public Consulta(int id, int idMascota, LocalDate fecha, String motivo, String diagnostico, String observaciones) {
        this.id = id;
        this.idMascota = idMascota;
        this.fecha = fecha;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.observaciones = observaciones;
    }

    public Consulta(int idMascota, LocalDate fecha, String motivo, String diagnostico, String observaciones) {
        this.idMascota = idMascota;
        this.fecha = fecha;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.observaciones = observaciones;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}