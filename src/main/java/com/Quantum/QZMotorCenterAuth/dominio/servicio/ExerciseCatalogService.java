package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.persistnecia.dao.ExerciseCatalogDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.ExerciseCatalogDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
public class ExerciseCatalogService {

    private final ExerciseCatalogDAO exerciseCatalogDAO;

    @Autowired
    public ExerciseCatalogService(ExerciseCatalogDAO exerciseCatalogDAO) {
        this.exerciseCatalogDAO = exerciseCatalogDAO;
    }

    public ExerciseCatalogDto save(ExerciseCatalogDto dto) {
        log.info("Creando ejercicio en catálogo: {}", dto.getNombre());
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del ejercicio es obligatorio");
        }
        ExerciseCatalogDto creado = exerciseCatalogDAO.save(dto);
        log.info("Ejercicio creado con ID: {}", creado.getIdExercise());
        return creado;
    }

    @Transactional(readOnly = true)
    public ExerciseCatalogDto findById(Integer id) {
        return exerciseCatalogDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejercicio no encontrado con ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<ExerciseCatalogDto> findAll() {
        return exerciseCatalogDAO.findAll();
    }

    @Transactional(readOnly = true)
    public List<ExerciseCatalogDto> findByGrupoMuscular(String grupoMuscular) {
        return exerciseCatalogDAO.findByGrupoMuscular(grupoMuscular);
    }

    public ExerciseCatalogDto update(Integer id, ExerciseCatalogDto dto) {
        log.info("Actualizando ejercicio catálogo ID: {}", id);
        return exerciseCatalogDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("Ejercicio no encontrado con ID: " + id));
    }

    public void delete(Integer id) {
        log.info("Eliminando ejercicio catálogo ID: {}", id);
        if (!exerciseCatalogDAO.delete(id)) {
            throw new RuntimeException("Ejercicio no encontrado con ID: " + id);
        }
    }
}
