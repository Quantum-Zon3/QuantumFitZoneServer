package com.Quantum.QZMotorCenterAuth.persistnecia.dao;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.PersonaDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Persona;
import com.Quantum.QZMotorCenterAuth.persistnecia.mapper.PersonaMapper;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.PersonaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PersonaDAO {
    private final PersonaRepository personaRepository;
    private final PersonaMapper personaMapper;

    public PersonaDto save(PersonaDto dto) {
        Persona persona = personaMapper.toEntity(dto);
        personaRepository.save(persona);
        return personaMapper.toDto(persona);
    }

    public Optional<PersonaDto> findById(String correo) {
        return personaRepository.findById(correo).map(personaMapper::toDto);
    }

    public List<PersonaDto> findAll() {
        return personaMapper.toDtos(personaRepository.findAll());
    }

    public Optional<PersonaDto> update(String correo, PersonaDto dto) {
        return personaRepository.findById(correo).map(persona -> {
            personaMapper.updateEntity(dto, persona);
            Persona updated = personaRepository.save(persona);
            return personaMapper.toDto(updated);
        });
    }

    public boolean delete(String correo) {
        if (personaRepository.existsById(correo)) {
            personaRepository.deleteById(correo);
            return true;
        }
        return false;
    }
}
