package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.persistnecia.dao.HistorialEjercicioDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.HistorialEjercicioDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
public class HistorialEjercicioService {

    private final HistorialEjercicioDAO historialEjercicioDAO;

    @Autowired
    public HistorialEjercicioService(HistorialEjercicioDAO historialEjercicioDAO) {
        this.historialEjercicioDAO = historialEjercicioDAO;
    }

    public HistorialEjercicioDto save(HistorialEjercicioDto dto) {
        log.info("Creando historial ejercicio");
        if (dto.getIdHistorial() == null) {
            throw new IllegalArgumentException("El ID del historial es obligatorio");
        }
        return historialEjercicioDAO.save(dto);
    }

    @Transactional(readOnly = true)
    public HistorialEjercicioDto findById(Integer id) {
        return historialEjercicioDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Historial ejercicio no encontrado con ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<HistorialEjercicioDto> findAll() {
        return historialEjercicioDAO.findAll();
    }

    @Transactional(readOnly = true)
    public List<HistorialEjercicioDto> findByIdHistorial(Integer idHistorial) {
        return historialEjercicioDAO.findByIdHistorial(idHistorial);
    }

    public HistorialEjercicioDto update(Integer id, HistorialEjercicioDto dto) {
        return historialEjercicioDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("Historial ejercicio no encontrado con ID: " + id));
    }

    public void delete(Integer id) {
        if (!historialEjercicioDAO.delete(id)) {
            throw new RuntimeException("Historial ejercicio no encontrado con ID: " + id);
        }
    }
}
