package com.Quantum.QZMotorCenterAuth.persistnecia.dao;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.RutinaDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Rutina;
import com.Quantum.QZMotorCenterAuth.persistnecia.mapper.RutinaMapper;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.RutinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RutinaDAO {
    private final RutinaRepository rutinaRepository;
    private final RutinaMapper rutinaMapper;

    public RutinaDto save(RutinaDto dto) {
        Rutina entity = rutinaMapper.toEntity(dto);
        rutinaRepository.save(entity);
        return rutinaMapper.toDto(entity);
    }

    public Optional<RutinaDto> findById(Integer id) {
        return rutinaRepository.findById(id).map(rutinaMapper::toDto);
    }

    public List<RutinaDto> findAll() {
        return rutinaMapper.toDtos(rutinaRepository.findAll());
    }

    public Optional<RutinaDto> update(Integer id, RutinaDto dto) {
        return rutinaRepository.findById(id).map(entity -> {
            rutinaMapper.updateEntity(dto, entity);
            Rutina updated = rutinaRepository.save(entity);
            return rutinaMapper.toDto(updated);
        });
    }

    public boolean delete(Integer id) {
        if (rutinaRepository.existsById(id)) {
            rutinaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
