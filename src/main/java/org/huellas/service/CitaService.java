package org.huellas.service;

import org.huellas.dao.CitaDAO;
import org.huellas.dao.MascotaDAO;
import org.huellas.dao.impl.CitaDAOImpl;
import org.huellas.dao.impl.MascotaDAOImpl;
import org.huellas.model.Cita;
import org.huellas.model.Mascota;
import org.huellas.util.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class CitaService {

    private CitaDAO citaDAO = new CitaDAOImpl();
    private MascotaDAO mascotaDAO = new MascotaDAOImpl();

    public boolean validarHorario(int veterinarioId, LocalDateTime fechaHora) {
        return !citaDAO.existeConflicto(veterinarioId, fechaHora);
    }

    public void registrarMascotaYCita(Mascota mascota, Cita cita) {
        try (Connection con = ConexionDB.getConnection()) {
            con.setAutoCommit(false);
            try {
                String sqlMascota = "INSERT INTO mascota (nombre, especie, raza, cliente_id) VALUES (?,?,?,?)";
                PreparedStatement psMascota = con.prepareStatement(sqlMascota, new String[]{"id"});
                psMascota.setString(1, mascota.getNombre());
                psMascota.setString(2, mascota.getEspecie());
                psMascota.setString(3, mascota.getRaza());
                psMascota.setInt(4, mascota.getClienteId());
                psMascota.executeUpdate();

                var rs = psMascota.getGeneratedKeys();
                if (rs.next()) {
                    cita.setMascotaId(rs.getInt(1));
                }

                if (!validarHorario(cita.getVeterinarioId(), cita.getFechaHora())) {
                    con.rollback();
                    System.out.println("Error: El veterinario ya tiene una cita a esa hora.");
                    return;
                }

                String sqlCita = "INSERT INTO cita (fecha_hora, motivo, estado, mascota_id, veterinario_id) VALUES (?,?,?,?,?)";
                PreparedStatement psCita = con.prepareStatement(sqlCita);
                psCita.setObject(1, cita.getFechaHora());
                psCita.setString(2, cita.getMotivo());
                psCita.setString(3, cita.getEstado());
                psCita.setInt(4, cita.getMascotaId());
                psCita.setInt(5, cita.getVeterinarioId());
                psCita.executeUpdate();

                con.commit();
                System.out.println("Mascota y cita registradas exitosamente.");

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Error en la transacción: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}