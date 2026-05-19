package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.dominio.excepcion.RecursoDuplicadoException;
import com.Quantum.QZMotorCenterAuth.dominio.excepcion.RecursoNoEncontradoException;
import com.Quantum.QZMotorCenterAuth.persistnecia.dao.MaquinaDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.MaquinaDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.MaquinaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
public class MaquinaService {

    private final MaquinaDAO maquinaDAO;
    private final MaquinaRepository maquinaRepository;

    @Autowired
    public MaquinaService(MaquinaDAO maquinaDAO, MaquinaRepository maquinaRepository) {
        this.maquinaDAO = maquinaDAO;
        this.maquinaRepository = maquinaRepository;
    }

    public MaquinaDto save(MaquinaDto dto) {
        log.info("Creando nueva maquina: {}", dto.getNombre());
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la maquina es obligatorio");
        }

        // Validacion de duplicado
        if (maquinaRepository.findByNombre(dto.getNombre().trim()).isPresent()) {
            throw new RecursoDuplicadoException("Ya existe una maquina registrada con el nombre: " + dto.getNombre());
        }

        MaquinaDto creada = maquinaDAO.save(dto);
        log.info("Maquina creada con ID: {}", creada.getIdMaquina());
        return creada;
    }

    @Transactional(readOnly = true)
    public MaquinaDto findById(Integer id) {
        return maquinaDAO.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Maquina no encontrada con ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<MaquinaDto> findAll() {
        return maquinaDAO.findAll();
    }

    public MaquinaDto update(Integer id, MaquinaDto dto) {
        log.info("Actualizando maquina ID: {}", id);
        
        // Validar si existe la maquina
        findById(id);

        // Validacion de duplicado de nombre (si cambio el nombre)
        if (dto.getNombre() != null && !dto.getNombre().trim().isEmpty()) {
            maquinaRepository.findByNombre(dto.getNombre().trim()).ifPresent(m -> {
                if (!m.getIdMaquina().equals(id)) {
                    throw new RecursoDuplicadoException("Ya existe otra maquina registrada con el nombre: " + dto.getNombre());
                }
            });
        }

        return maquinaDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("Error inesperado al actualizar la maquina con ID: " + id));
    }

    public void delete(Integer id) {
        log.info("Eliminando maquina ID: {}", id);
        findById(id); // Validar si existe
        if (!maquinaDAO.delete(id)) {
            throw new RuntimeException("Error inesperado al eliminar la maquina con ID: " + id);
        }
    }
}
