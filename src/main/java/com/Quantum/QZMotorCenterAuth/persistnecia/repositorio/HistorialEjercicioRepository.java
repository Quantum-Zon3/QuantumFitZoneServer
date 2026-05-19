package com.Quantum.QZMotorCenterAuth.persistnecia.repositorio;

import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.HistorialEjercicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistorialEjercicioRepository extends JpaRepository<HistorialEjercicio, Integer> {
    List<HistorialEjercicio> findByIdHistorial(Integer idHistorial);
    List<HistorialEjercicio> findByCorreoUsuario(String correoUsuario);
    List<HistorialEjercicio> findByIdHistorialOrderByOrdenAsc(Integer idHistorial);
}
