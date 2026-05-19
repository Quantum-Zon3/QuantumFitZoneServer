package com.Quantum.QZMotorCenterAuth.persistnecia.dao;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.MaquinaDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Maquina;
import com.Quantum.QZMotorCenterAuth.persistnecia.mapper.MaquinaMapper;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.MaquinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MaquinaDAO {
    private final MaquinaRepository maquinaRepository;
    private final MaquinaMapper maquinaMapper;

    public MaquinaDto save(MaquinaDto dto) {
        Maquina entity = maquinaMapper.toEntity(dto);
        maquinaRepository.save(entity);
        return maquinaMapper.toDto(entity);
    }

    public Optional<MaquinaDto> findById(Integer id) {
        return maquinaRepository.findById(id).map(maquinaMapper::toDto);
    }

    public List<MaquinaDto> findAll() {
        return maquinaMapper.toDtos(maquinaRepository.findAll());
    }

    public Optional<MaquinaDto> update(Integer id, MaquinaDto dto) {
        return maquinaRepository.findById(id).map(entity -> {
            maquinaMapper.updateEntity(dto, entity);
            Maquina updated = maquinaRepository.save(entity);
            return maquinaMapper.toDto(updated);
        });
    }

    public boolean delete(Integer id) {
        if (maquinaRepository.existsById(id)) {
            maquinaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
