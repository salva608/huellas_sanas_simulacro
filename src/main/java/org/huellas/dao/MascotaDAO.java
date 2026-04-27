package org.huellas.dao;

import org.huellas.model.Mascota;

import java.util.List;

public interface MascotaDAO {

    void crear (Mascota mascota);
    Mascota buscarPorId(int id);
    List<Mascota> listar();

}
