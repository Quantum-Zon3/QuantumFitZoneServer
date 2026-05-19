package com.Quantum.QZMotorCenterAuth.persistnecia.dao;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.ExerciseCatalogDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.ExerciseCatalog;
import com.Quantum.QZMotorCenterAuth.persistnecia.mapper.ExerciseCatalogMapper;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.ExerciseCatalogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ExerciseCatalogDAO {
    private final ExerciseCatalogRepository repository;
    private final ExerciseCatalogMapper mapper;

    public ExerciseCatalogDto save(ExerciseCatalogDto dto) {
        ExerciseCatalog entity = mapper.toEntity(dto);
        repository.save(entity);
        return mapper.toDto(entity);
    }

    public Optional<ExerciseCatalogDto> findById(Integer id) {
        return repository.findById(id).map(mapper::toDto);
    }

    public List<ExerciseCatalogDto> findAll() {
        return mapper.toDtos(repository.findAll());
    }

    public List<ExerciseCatalogDto> findByGrupoMuscular(String grupoMuscular) {
        return mapper.toDtos(repository.findByGrupoMuscular(grupoMuscular));
    }

    public Optional<ExerciseCatalogDto> update(Integer id, ExerciseCatalogDto dto) {
        return repository.findById(id).map(entity -> {
            mapper.updateEntity(dto, entity);
            ExerciseCatalog updated = repository.save(entity);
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
