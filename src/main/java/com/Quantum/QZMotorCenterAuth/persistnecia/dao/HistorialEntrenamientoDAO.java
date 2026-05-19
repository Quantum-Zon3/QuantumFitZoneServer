package com.Quantum.QZMotorCenterAuth.persistnecia.dao;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.HistorialEntrenamientoDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.HistorialEntrenamiento;
import com.Quantum.QZMotorCenterAuth.persistnecia.mapper.HistorialEntrenamientoMapper;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.HistorialEntrenamientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class HistorialEntrenamientoDAO {
    private final HistorialEntrenamientoRepository repository;
    private final HistorialEntrenamientoMapper mapper;

    public HistorialEntrenamientoDto save(HistorialEntrenamientoDto dto) {
        HistorialEntrenamiento entity = mapper.toEntity(dto);
        repository.save(entity);
        return mapper.toDto(entity);
    }

    public Optional<HistorialEntrenamientoDto> findById(Integer id) {
        return repository.findById(id).map(mapper::toDto);
    }

    public List<HistorialEntrenamientoDto> findAll() {
        return mapper.toDtos(repository.findAll());
    }

    public List<HistorialEntrenamientoDto> findByCorreoUsuario(String correo) {
        return mapper.toDtos(repository.findByCorreoUsuarioOrderByFechaDesc(correo));
    }

    public Optional<HistorialEntrenamientoDto> update(Integer id, HistorialEntrenamientoDto dto) {
        return repository.findById(id).map(entity -> {
            mapper.updateEntity(dto, entity);
            HistorialEntrenamiento updated = repository.save(entity);
            return mapper.toDto(updated);
        });
    }

    public boolean delete(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
