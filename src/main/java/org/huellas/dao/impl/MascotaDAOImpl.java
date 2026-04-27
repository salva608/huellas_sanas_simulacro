package org.huellas.dao.impl;

import org.huellas.dao.MascotaDAO;
import org.huellas.model.Mascota;
import org.huellas.util.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAOImpl implements MascotaDAO {

    @Override
    public void crear(Mascota mascota) {
        String sql = "INSERT INTO mascota (nombre, especie, raza, cliente_id) VALUES (?,?,?,?)";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setString(3, mascota.getRaza());
            ps.setInt(4, mascota.getClienteId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al crear mascota: " + e.getMessage());
        }
    }

    @Override
    public Mascota buscarPorId(int id) {
        String sql = "SELECT * FROM mascota WHERE id = ?";
        try (Connection con = ConexionDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
       ps.setInt(1, id);
       ResultSet rs = ps.executeQuery();
       if (rs.next()) {
           return new Mascota(
                   rs.getInt("id"),
                   rs.getString("nombre"),
                   rs.getString("especie"),
                   rs.getString("raza"),
                   rs.getInt("cliente_id")
           );
       }

        }catch (SQLException e){
            System.out.println("Error al buscar mascota: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Mascota> listar() {
        List<Mascota> lista = new ArrayList<>();
        String sql = "SELECT * FROM mascota";
        try (Connection con = ConexionDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){
       while (rs.next()){
           lista.add(new Mascota(
                   rs.getInt("id"),
                   rs.getString("nombre"),
                   rs.getString("especie"),
                   rs.getString("raza"),
                   rs.getInt("cliente_id")
           ));
       }
        }catch (SQLException e) {
            System.out.println("Error al listar mascotas : " + e.getMessage());
        }
        return lista;
    }
}
