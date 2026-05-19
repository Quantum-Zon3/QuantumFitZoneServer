package com.Quantum.QZMotorCenterAuth.persistnecia.repositorio;

import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.ExerciseCatalog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExerciseCatalogRepository extends JpaRepository<ExerciseCatalog, Integer> {
    List<ExerciseCatalog> findByGrupoMuscular(String grupoMuscular);
    List<ExerciseCatalog> findByIdMaquina(Integer idMaquina);
}
