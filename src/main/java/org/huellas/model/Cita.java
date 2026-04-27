package org.huellas.model;

import java.time.LocalDateTime;

public class Cita {

    private int id;
    private LocalDateTime fechaHora;
    private String motivo;
    private String estado;
    private int mascotaId;
    private int veterinarioId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getMascotaId() {
        return mascotaId;
    }

    public void setMascotaId(int mascotaId) {
        this.mascotaId = mascotaId;
    }

    public int getVeterinarioId() {
        return veterinarioId;
    }

    public void setVeterinarioId(int veterinarioId) {
        this.veterinarioId = veterinarioId;
    }

    public Cita(int veterinarioId, int mascotaId, String estado, String motivo, LocalDateTime fechaHora, int id) {
        this.veterinarioId = veterinarioId;
        this.mascotaId = mascotaId;
        this.estado = estado;
        this.motivo = motivo;
        this.fechaHora = fechaHora;
        this.id = id;
    }
}
