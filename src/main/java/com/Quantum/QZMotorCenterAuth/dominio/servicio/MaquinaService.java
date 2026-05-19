package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.persistnecia.dao.MaquinaDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.MaquinaDto;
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

    @Autowired
    public MaquinaService(MaquinaDAO maquinaDAO) {
        this.maquinaDAO = maquinaDAO;
    }

    public MaquinaDto save(MaquinaDto dto) {
        log.info("Creando nueva máquina: {}", dto.getNombre());
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la máquina es obligatorio");
        }
        MaquinaDto creada = maquinaDAO.save(dto);
        log.info("Máquina creada con ID: {}", creada.getIdMaquina());
        return creada;
    }

    @Transactional(readOnly = true)
    public MaquinaDto findById(Integer id) {
        return maquinaDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Máquina no encontrada con ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<MaquinaDto> findAll() {
        return maquinaDAO.findAll();
    }

    public MaquinaDto update(Integer id, MaquinaDto dto) {
        log.info("Actualizando máquina ID: {}", id);
        return maquinaDAO.update(id, dto)
                .orElseThrow(() -> new RuntimeException("Máquina no encontrada con ID: " + id));
    }

    public void delete(Integer id) {
        log.info("Eliminando máquina ID: {}", id);
        if (!maquinaDAO.delete(id)) {
            throw new RuntimeException("Máquina no encontrada con ID: " + id);
        }
    }
}
