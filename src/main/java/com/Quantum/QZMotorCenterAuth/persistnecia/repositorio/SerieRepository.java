package com.Quantum.QZMotorCenterAuth.persistnecia.repositorio;

import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Serie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SerieRepository extends JpaRepository<Serie, Integer> {
    List<Serie> findByIdEjercicio(Integer idEjercicio);
    List<Serie> findByIdEjercicioOrderByNumeroSerieAsc(Integer idEjercicio);
    void deleteByIdEjercicio(Integer idEjercicio);
}
