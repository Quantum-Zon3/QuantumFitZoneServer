package com.Quantum.QZMotorCenterAuth.persistnecia.dao;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.EjercicioDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Ejercicio;
import com.Quantum.QZMotorCenterAuth.persistnecia.mapper.EjercicioMapper;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.EjercicioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EjercicioDAO {
    private final EjercicioRepository repository;
    private final EjercicioMapper mapper;

    public EjercicioDto save(EjercicioDto dto) {
        Ejercicio entity = mapper.toEntity(dto);
        repository.save(entity);
        return mapper.toDto(entity);
    }

    public Optional<EjercicioDto> findById(Integer id) {
        return repository.findById(id).map(mapper::toDto);
    }

    public List<EjercicioDto> findAll() {
        return mapper.toDtos(repository.findAll());
    }

    public List<EjercicioDto> findByIdRutina(Integer idRutina) {
        return mapper.toDtos(repository.findByIdRutina(idRutina));
    }

    public Optional<EjercicioDto> update(Integer id, EjercicioDto dto) {
        return repository.findById(id).map(entity -> {
            mapper.updateEntity(dto, entity);
            Ejercicio updated = repository.save(entity);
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
