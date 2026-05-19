package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.persistnecia.dao.EjercicioDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dao.SerieDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.EjercicioDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.SerieDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
public class EjercicioService {

    private final EjercicioDAO ejercicioDAO;
    private final SerieDAO serieDAO;

    @Autowired
    public EjercicioService(EjercicioDAO ejercicioDAO, SerieDAO serieDAO) {
        this.ejercicioDAO = ejercicioDAO;
        this.serieDAO = serieDAO;
    }

    public EjercicioDto save(EjercicioDto dto) {
        log.info("Creando nuevo ejercicio para rutina: {}", dto.getIdRutina());
        if (dto.getIdRutina() == null) {
            throw new IllegalArgumentException("El ID de rutina es obligatorio");
        }
        if (dto.getIdMaquina() == null) {
            throw new IllegalArgumentException("El ID de máquina es obligatorio");
        }
        EjercicioDto creado = ejercicioDAO.save(dto);

        // Si vienen series en el DTO, guardarlas
        if (dto.getSeries() != null && !dto.getSeries().isEmpty()) {
            for (SerieDto serie : dto.getSeries()) {
                serie.setIdEjercicio(creado.getIdEjercicio());
                serieDAO.save(serie);
            }
        }

        // Retornar con series
        creado.setSeries(serieDAO.findByIdEjercicio(creado.getIdEjercicio()));
        log.info("Ejercicio creado con ID: {}", creado.getIdEjercicio());
        return creado;
    }

    @Transactional(readOnly = true)
    public EjercicioDto findById(Integer id) {
        EjercicioDto dto = ejercicioDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejercicio no encontrado con ID: " + id));
        dto.setSeries(serieDAO.findByIdEjercicio(id));
        return dto;
    }

    @Transactional(readOnly = true)
    public List<EjercicioDto> findAll() {
        List<EjercicioDto> ejercicios = ejercicioDAO.findAll();
        ejercicios.forEach(e -> e.setSeries(serieDAO.findByIdEjercicio(e.getIdEjercicio())));
        return ejercicios;
    }

    @Transactional(readOnly = true)
    public List<EjercicioDto> findByIdRutina(Integer idRutina) {
        List<EjercicioDto> ejercicios = ejercicioDAO.findByIdRutina(idRutina);
        ejercicios.forEach(e -> e.setSeries(serieDAO.findByIdEjercicio(e.getIdEjercicio())));
        return ejercicios;
    }

    public EjercicioDto update(Integer id, EjercicioDto dto) {
        log.info("Actualizando ejercicio ID: {}", id);
        EjercicioDto updated = ejercicioDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("Ejercicio no encontrado con ID: " + id));
        updated.setSeries(serieDAO.findByIdEjercicio(id));
        return updated;
    }

    public void delete(Integer id) {
        log.info("Eliminando ejercicio ID: {}", id);
        if (!ejercicioDAO.delete(id)) {
            throw new RuntimeException("Ejercicio no encontrado con ID: " + id);
        }
    }
}
