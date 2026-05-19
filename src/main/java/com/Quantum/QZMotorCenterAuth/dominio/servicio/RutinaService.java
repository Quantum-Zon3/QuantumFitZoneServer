package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.dominio.excepcion.RecursoDuplicadoException;
import com.Quantum.QZMotorCenterAuth.dominio.excepcion.RecursoNoEncontradoException;
import com.Quantum.QZMotorCenterAuth.persistnecia.dao.RutinaDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.RutinaDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.RutinaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
public class RutinaService {

    private final RutinaDAO rutinaDAO;
    private final RutinaRepository rutinaRepository;

    @Autowired
    public RutinaService(RutinaDAO rutinaDAO, RutinaRepository rutinaRepository) {
        this.rutinaDAO = rutinaDAO;
        this.rutinaRepository = rutinaRepository;
    }

    public RutinaDto save(RutinaDto dto) {
        log.info("Creando nueva rutina: {}", dto.getNombre());
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la rutina es obligatorio");
        }

        // Validacion de duplicado
        if (rutinaRepository.findByNombre(dto.getNombre().trim()).isPresent()) {
            throw new RecursoDuplicadoException("Ya existe una rutina registrada con el nombre: " + dto.getNombre());
        }

        RutinaDto creada = rutinaDAO.save(dto);
        log.info("Rutina creada con ID: {}", creada.getIdRutina());
        return creada;
    }

    @Transactional(readOnly = true)
    public RutinaDto findById(Integer id) {
        return rutinaDAO.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Rutina no encontrada con ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<RutinaDto> findAll() {
        return rutinaDAO.findAll();
    }

    public RutinaDto update(Integer id, RutinaDto dto) {
        log.info("Actualizando rutina ID: {}", id);
        
        // Validar si existe
        findById(id);

        // Validar duplicado si cambia nombre
        if (dto.getNombre() != null && !dto.getNombre().trim().isEmpty()) {
            rutinaRepository.findByNombre(dto.getNombre().trim()).ifPresent(r -> {
                if (!r.getIdRutina().equals(id)) {
                    throw new RecursoDuplicadoException("Ya existe otra rutina registrada con el nombre: " + dto.getNombre());
                }
            });
        }

        return rutinaDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("Error inesperado al actualizar la rutina con ID: " + id));
    }

    public void delete(Integer id) {
        log.info("Eliminando rutina ID: {}", id);
        findById(id); // Validar si existe
        if (!rutinaDAO.delete(id)) {
            throw new RuntimeException("Error inesperado al eliminar la rutina con ID: " + id);
        }
    }
}
