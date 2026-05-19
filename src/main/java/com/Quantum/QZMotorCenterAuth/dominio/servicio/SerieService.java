package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.persistnecia.dao.SerieDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.SerieDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
public class SerieService {

    private final SerieDAO serieDAO;

    @Autowired
    public SerieService(SerieDAO serieDAO) {
        this.serieDAO = serieDAO;
    }

    public SerieDto save(SerieDto dto) {
        log.info("Creando nueva serie para ejercicio: {}", dto.getIdEjercicio());
        if (dto.getIdEjercicio() == null) {
            throw new IllegalArgumentException("El ID del ejercicio es obligatorio");
        }
        SerieDto creada = serieDAO.save(dto);
        log.info("Serie creada con ID: {}", creada.getIdSerie());
        return creada;
    }

    @Transactional(readOnly = true)
    public SerieDto findById(Integer id) {
        return serieDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Serie no encontrada con ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<SerieDto> findAll() {
        return serieDAO.findAll();
    }

    @Transactional(readOnly = true)
    public List<SerieDto> findByIdEjercicio(Integer idEjercicio) {
        return serieDAO.findByIdEjercicio(idEjercicio);
    }

    public SerieDto update(Integer id, SerieDto dto) {
        log.info("Actualizando serie ID: {}", id);
        return serieDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("Serie no encontrada con ID: " + id));
    }

    public void delete(Integer id) {
        log.info("Eliminando serie ID: {}", id);
        if (!serieDAO.delete(id)) {
            throw new RuntimeException("Serie no encontrada con ID: " + id);
        }
    }
}
