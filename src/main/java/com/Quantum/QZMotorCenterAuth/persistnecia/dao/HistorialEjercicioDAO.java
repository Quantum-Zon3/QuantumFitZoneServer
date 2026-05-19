package com.Quantum.QZMotorCenterAuth.persistnecia.dao;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.HistorialEjercicioDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.HistorialEjercicio;
import com.Quantum.QZMotorCenterAuth.persistnecia.mapper.HistorialEjercicioMapper;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.HistorialEjercicioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class HistorialEjercicioDAO {
    private final HistorialEjercicioRepository repository;
    private final HistorialEjercicioMapper mapper;

    public HistorialEjercicioDto save(HistorialEjercicioDto dto) {
        HistorialEjercicio entity = mapper.toEntity(dto);
        repository.save(entity);
        return mapper.toDto(entity);
    }

    public Optional<HistorialEjercicioDto> findById(Integer id) {
        return repository.findById(id).map(mapper::toDto);
    }

    public List<HistorialEjercicioDto> findAll() {
        return mapper.toDtos(repository.findAll());
    }

    public List<HistorialEjercicioDto> findByIdHistorial(Integer idHistorial) {
        return mapper.toDtos(repository.findByIdHistorialOrderByOrdenAsc(idHistorial));
    }

    public List<HistorialEjercicioDto> findByCorreoUsuario(String correo) {
        return mapper.toDtos(repository.findByCorreoUsuario(correo));
    }

    public Optional<HistorialEjercicioDto> update(Integer id, HistorialEjercicioDto dto) {
        return repository.findById(id).map(entity -> {
            mapper.updateEntity(dto, entity);
            HistorialEjercicio updated = repository.save(entity);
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
