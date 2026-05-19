package com.Quantum.QZMotorCenterAuth.persistnecia.repositorio;

import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.HistorialEntrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistorialEntrenamientoRepository extends JpaRepository<HistorialEntrenamiento, Integer> {
    List<HistorialEntrenamiento> findByCorreoUsuario(String correoUsuario);
    List<HistorialEntrenamiento> findByCorreoUsuarioOrderByFechaDesc(String correoUsuario);
}
