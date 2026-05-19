package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.persistnecia.dao.HistorialEntrenamientoDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.HistorialEntrenamientoDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
public class HistorialEntrenamientoService {

    private final HistorialEntrenamientoDAO historialDAO;

    @Autowired
    public HistorialEntrenamientoService(HistorialEntrenamientoDAO historialDAO) {
        this.historialDAO = historialDAO;
    }

    public HistorialEntrenamientoDto save(HistorialEntrenamientoDto dto) {
        log.info("Creando historial de entrenamiento para: {}", dto.getCorreoUsuario());
        if (dto.getCorreoUsuario() == null || dto.getCorreoUsuario().trim().isEmpty()) {
            throw new IllegalArgumentException("El correo del usuario es obligatorio");
        }
        if (dto.getTitulo() == null || dto.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("El titulo es obligatorio");
        }
        return historialDAO.save(dto);
    }

    @Transactional(readOnly = true)
    public HistorialEntrenamientoDto findById(Integer id) {
        return historialDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Historial no encontrado con ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<HistorialEntrenamientoDto> findAll() {
        return historialDAO.findAll();
    }

    @Transactional(readOnly = true)
    public List<HistorialEntrenamientoDto> findByCorreoUsuario(String correo) {
        return historialDAO.findByCorreoUsuario(correo);
    }

    public HistorialEntrenamientoDto update(Integer id, HistorialEntrenamientoDto dto) {
        return historialDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("Historial no encontrado con ID: " + id));
    }

    public void delete(Integer id) {
        if (!historialDAO.delete(id)) {
            throw new RuntimeException("Historial no encontrado con ID: " + id);
        }
    }
}
