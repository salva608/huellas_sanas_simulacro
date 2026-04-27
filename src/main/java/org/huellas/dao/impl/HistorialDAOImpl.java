package org.huellas.dao.impl;

import org.huellas.dao.HistorialDAO;
import org.huellas.model.HistorialMedico;
import org.huellas.util.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HistorialDAOImpl implements HistorialDAO {

    @Override
    public void crear(HistorialMedico historial) {
        String sql = "INSERT INTO historial_medico (fecha, diagnostico, tratamiento, mascota_id) VALUES (?,?,?,?)";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(historial.getFecha()));
            ps.setString(2, historial.getDiagnostico());
            ps.setString(3, historial.getTratamiento());
            ps.setInt(4, historial.getMascotaId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al crear historial: " + e.getMessage());
        }
    }

    @Override
    public List<HistorialMedico> listarPorMascotas(int mascotaId) {
        List<HistorialMedico> lista = new ArrayList<>();
        String sql = "SELECT * FROM historial_medico WHERE mascota_id = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, mascotaId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new HistorialMedico(
                        rs.getInt("id"),
                        rs.getDate("fecha").toLocalDate(),
                        rs.getString("diagnostico"),
                        rs.getString("tratamiento"),
                        rs.getInt("mascota_id")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar historial: " + e.getMessage());
        }
        return lista;
    }
}