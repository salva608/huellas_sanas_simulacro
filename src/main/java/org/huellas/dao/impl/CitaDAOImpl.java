package org.huellas.dao.impl;

import org.huellas.dao.CitaDAO;
import org.huellas.model.Cita;
import org.huellas.util.ConexionDB;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CitaDAOImpl implements CitaDAO {

    @Override
    public void crear(Cita cita) {
        String sql = "INSERT INTO cita (fecha_hora, motivo, estado, mascota_id, veterinario_id) VALUES (?,?,?,?,?)";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(cita.getFechaHora()));
            ps.setString(2, cita.getMotivo());
            ps.setString(3, cita.getEstado());
            ps.setInt(4, cita.getMascotaId());
            ps.setInt(5, cita.getVeterinarioId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al crear cita: " + e.getMessage());
        }
    }

    @Override
    public Cita buscarPorId(int id) {
        String sql = "SELECT * FROM cita WHERE id = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Cita(
                        rs.getInt("id"),
                        rs.getInt("mascota_id"),
                        rs.getString("motivo"),
                        rs.getString("estado"),
                        rs.getTimestamp("fecha_hora").toLocalDateTime(),
                        rs.getInt("veterinario_id")
                                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar cita: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Cita> listar() {
        List<Cita> lista = new ArrayList<>();
        String sql = "SELECT * FROM cita";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Cita(
                        rs.getInt("veterinario_id"),
                        rs.getInt("mascota_id"),
                        rs.getString("estado"),
                        rs.getString("motivo"),
                        rs.getTimestamp("fecha_hora").toLocalDateTime(),
                        rs.getInt("id")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar citas: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean existeConflicto(int veterinarioId, LocalDateTime fechaHora) {
        String sql = "SELECT COUNT(*) FROM cita WHERE veterinario_id = ? AND fecha_hora = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, veterinarioId);
            ps.setTimestamp(2, Timestamp.valueOf(fechaHora));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar conflicto: " + e.getMessage());
        }
        return false;
    }
}