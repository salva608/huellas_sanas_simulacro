package org.huellas.dao;

import org.huellas.model.HistorialMedico;

import java.util.List;

public interface HistorialDAO {

    void crear (HistorialMedico historial);
    List<HistorialMedico> listarPorMascotas(int mascotaId);

}
