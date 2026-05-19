package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.dominio.excepcion.RecursoDuplicadoException;
import com.Quantum.QZMotorCenterAuth.dominio.excepcion.RecursoNoEncontradoException;
import com.Quantum.QZMotorCenterAuth.persistnecia.dao.ExerciseCatalogDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.ExerciseCatalogDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.ExerciseCatalogRepository;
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
    private final ExerciseCatalogRepository repository;

    @Autowired
    public ExerciseCatalogService(ExerciseCatalogDAO exerciseCatalogDAO, ExerciseCatalogRepository repository) {
        this.exerciseCatalogDAO = exerciseCatalogDAO;
        this.repository = repository;
    }

    public ExerciseCatalogDto save(ExerciseCatalogDto dto) {
        log.info("Creando ejercicio en catalogo: {}", dto.getNombre());
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del ejercicio es obligatorio");
        }

        // Validacion de duplicado
        if (repository.findByNombre(dto.getNombre().trim()).isPresent()) {
            throw new RecursoDuplicadoException("Ya existe un ejercicio en el catalogo con el nombre: " + dto.getNombre());
        }

        ExerciseCatalogDto creado = exerciseCatalogDAO.save(dto);
        log.info("Ejercicio creado con ID: {}", creado.getIdExercise());
        return creado;
    }

    @Transactional(readOnly = true)
    public ExerciseCatalogDto findById(Integer id) {
        return exerciseCatalogDAO.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Ejercicio del catalogo no encontrado con ID: " + id));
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
        log.info("Actualizando ejercicio catalogo ID: {}", id);
        
        // Validar si existe
        findById(id);

        // Validacion de duplicado si cambia nombre
        if (dto.getNombre() != null && !dto.getNombre().trim().isEmpty()) {
            repository.findByNombre(dto.getNombre().trim()).ifPresent(e -> {
                if (!e.getIdExercise().equals(id)) {
                    throw new RecursoDuplicadoException("Ya existe otro ejercicio en el catalogo con el nombre: " + dto.getNombre());
                }
            });
        }

        return exerciseCatalogDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("Error inesperado al actualizar el ejercicio del catalogo con ID: " + id));
    }

    public void delete(Integer id) {
        log.info("Eliminando ejercicio catalogo ID: {}", id);
        findById(id); // Validar si existe
        if (!exerciseCatalogDAO.delete(id)) {
            throw new RuntimeException("Error inesperado al eliminar el ejercicio del catalogo con ID: " + id);
        }
    }
}
