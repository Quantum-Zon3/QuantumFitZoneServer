package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.persistnecia.dao.RutinaDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.RutinaDto;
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

    @Autowired
    public RutinaService(RutinaDAO rutinaDAO) {
        this.rutinaDAO = rutinaDAO;
    }

    public RutinaDto save(RutinaDto dto) {
        log.info("Creando nueva rutina: {}", dto.getNombre());
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la rutina es obligatorio");
        }
        RutinaDto creada = rutinaDAO.save(dto);
        log.info("Rutina creada con ID: {}", creada.getIdRutina());
        return creada;
    }

    @Transactional(readOnly = true)
    public RutinaDto findById(Integer id) {
        return rutinaDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Rutina no encontrada con ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<RutinaDto> findAll() {
        return rutinaDAO.findAll();
    }

    public RutinaDto update(Integer id, RutinaDto dto) {
        log.info("Actualizando rutina ID: {}", id);
        return rutinaDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("Rutina no encontrada con ID: " + id));
    }

    public void delete(Integer id) {
        log.info("Eliminando rutina ID: {}", id);
        if (!rutinaDAO.delete(id)) {
            throw new RuntimeException("Rutina no encontrada con ID: " + id);
        }
    }
}
