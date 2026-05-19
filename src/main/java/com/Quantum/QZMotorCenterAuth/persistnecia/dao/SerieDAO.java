package com.Quantum.QZMotorCenterAuth.persistnecia.dao;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.SerieDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Serie;
import com.Quantum.QZMotorCenterAuth.persistnecia.mapper.SerieMapper;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.SerieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class SerieDAO {
    private final SerieRepository repository;
    private final SerieMapper mapper;

    public SerieDto save(SerieDto dto) {
        Serie entity = mapper.toEntity(dto);
        repository.save(entity);
        return mapper.toDto(entity);
    }

    public Optional<SerieDto> findById(Integer id) {
        return repository.findById(id).map(mapper::toDto);
    }

    public List<SerieDto> findAll() {
        return mapper.toDtos(repository.findAll());
    }

    public List<SerieDto> findByIdEjercicio(Integer idEjercicio) {
        return mapper.toDtos(repository.findByIdEjercicioOrderByNumeroSerieAsc(idEjercicio));
    }

    public Optional<SerieDto> update(Integer id, SerieDto dto) {
        return repository.findById(id).map(entity -> {
            mapper.updateEntity(dto, entity);
            Serie updated = repository.save(entity);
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
