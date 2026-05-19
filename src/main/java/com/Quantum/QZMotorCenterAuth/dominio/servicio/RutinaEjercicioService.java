package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.persistnecia.dao.RutinaEjercicioDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.RutinaEjercicioDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
public class RutinaEjercicioService {

    private final RutinaEjercicioDAO rutinaEjercicioDAO;

    @Autowired
    public RutinaEjercicioService(RutinaEjercicioDAO rutinaEjercicioDAO) {
        this.rutinaEjercicioDAO = rutinaEjercicioDAO;
    }

    public RutinaEjercicioDto save(RutinaEjercicioDto dto) {
        log.info("Creando relación rutina-ejercicio");
        if (dto.getIdRutina() == null || dto.getIdExercise() == null) {
            throw new IllegalArgumentException("El ID de rutina y ejercicio son obligatorios");
        }
        return rutinaEjercicioDAO.save(dto);
    }

    @Transactional(readOnly = true)
    public RutinaEjercicioDto findById(Integer id) {
        return rutinaEjercicioDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("RutinaEjercicio no encontrada con ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<RutinaEjercicioDto> findAll() {
        return rutinaEjercicioDAO.findAll();
    }

    @Transactional(readOnly = true)
    public List<RutinaEjercicioDto> findByIdRutina(Integer idRutina) {
        return rutinaEjercicioDAO.findByIdRutina(idRutina);
    }

    public RutinaEjercicioDto update(Integer id, RutinaEjercicioDto dto) {
        log.info("Actualizando rutina-ejercicio ID: {}", id);
        return rutinaEjercicioDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("RutinaEjercicio no encontrada con ID: " + id));
    }

    public void delete(Integer id) {
        log.info("Eliminando rutina-ejercicio ID: {}", id);
        if (!rutinaEjercicioDAO.delete(id)) {
            throw new RuntimeException("RutinaEjercicio no encontrada con ID: " + id);
        }
    }
}
