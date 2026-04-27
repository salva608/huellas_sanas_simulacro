package org.huellas.controller;

import org.huellas.model.Cita;
import org.huellas.model.Mascota;
import org.huellas.service.CitaService;

import java.time.LocalDateTime;

public class CitaController {

    private CitaService citaService = new CitaService();

    public void registrarMascotaYCita(Mascota mascota, Cita cita) {
        if (!citaService.validarHorario(cita.getVeterinarioId(), cita.getFechaHora())) {
            System.out.println("Error: El veterinario ya tiene una cita a esa hora.");
            return;
        }
        citaService.registrarMascotaYCita(mascota, cita);
    }

    public boolean validarHorario(int veterinarioId, LocalDateTime fechaHora) {
        return citaService.validarHorario(veterinarioId, fechaHora);
    }
}