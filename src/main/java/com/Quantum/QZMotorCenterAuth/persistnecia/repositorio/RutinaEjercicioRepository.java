package com.Quantum.QZMotorCenterAuth.persistnecia.repositorio;

import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.RutinaEjercicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RutinaEjercicioRepository extends JpaRepository<RutinaEjercicio, Integer> {
    List<RutinaEjercicio> findByIdRutina(Integer idRutina);
    List<RutinaEjercicio> findByIdRutinaOrderByOrdenAsc(Integer idRutina);
    void deleteByIdRutina(Integer idRutina);
}
