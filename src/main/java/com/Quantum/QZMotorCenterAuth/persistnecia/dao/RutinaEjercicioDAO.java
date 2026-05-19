package com.Quantum.QZMotorCenterAuth.persistnecia.dao;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.RutinaEjercicioDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.RutinaEjercicio;
import com.Quantum.QZMotorCenterAuth.persistnecia.mapper.RutinaEjercicioMapper;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.RutinaEjercicioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RutinaEjercicioDAO {
    private final RutinaEjercicioRepository repository;
    private final RutinaEjercicioMapper mapper;

    public RutinaEjercicioDto save(RutinaEjercicioDto dto) {
        RutinaEjercicio entity = mapper.toEntity(dto);
        repository.save(entity);
        return mapper.toDto(entity);
    }

    public Optional<RutinaEjercicioDto> findById(Integer id) {
        return repository.findById(id).map(mapper::toDto);
    }

    public List<RutinaEjercicioDto> findAll() {
        return mapper.toDtos(repository.findAll());
    }

    public List<RutinaEjercicioDto> findByIdRutina(Integer idRutina) {
        return mapper.toDtos(repository.findByIdRutinaOrderByOrdenAsc(idRutina));
    }

    public Optional<RutinaEjercicioDto> update(Integer id, RutinaEjercicioDto dto) {
        return repository.findById(id).map(entity -> {
            mapper.updateEntity(dto, entity);
            RutinaEjercicio updated = repository.save(entity);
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
