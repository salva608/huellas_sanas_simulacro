package org.huellas;

import org.huellas.model.Cita;
import org.huellas.model.Mascota;
import org.huellas.service.CitaService;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class CitaServiceTest {

    private CitaService citaService = new CitaService();

    @Test
    public void testValidarHorarioDisponible() {
        LocalDateTime fechaFutura = LocalDateTime.of(2030, 1, 1, 10, 0);
        boolean disponible = citaService.validarHorario(999, fechaFutura);
        assertTrue(disponible, "El horario debería estar disponible");
    }

    @Test
    public void testRegistrarMascotaYCita() {
        Mascota mascota = new Mascota(1, "Labrador", "Perro", "Firulais", 0);
        Cita cita = new Cita(2, 0, "PENDIENTE", "Vacuna", LocalDateTime.now(), 0);
        assertDoesNotThrow(() -> citaService.registrarMascotaYCita(mascota, cita));
    }
}