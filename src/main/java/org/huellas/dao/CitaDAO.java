package org.huellas.dao;

import org.huellas.model.Cita;

import java.time.LocalDateTime;
import java.util.List;

public interface CitaDAO {

    void crear(Cita cita);
    Cita buscarPorId(int id);
    List<Cita> listar();
    boolean existeConflicto(int veterinarioId, LocalDateTime fechaHora);

}
