package com.Quantum.QZMotorCenterAuth.dominio.servicio;

import com.Quantum.QZMotorCenterAuth.dominio.excepcion.RecursoDuplicadoException;
import com.Quantum.QZMotorCenterAuth.dominio.excepcion.RecursoNoEncontradoException;
import com.Quantum.QZMotorCenterAuth.persistnecia.dao.PersonaDAO;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.PersonaDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
public class PersonaService {

    private final PersonaDAO personaDAO;

    @Autowired
    public PersonaService(PersonaDAO personaDAO) {
        this.personaDAO = personaDAO;
    }

    public PersonaDto save(PersonaDto dto) {
        log.info("Creando nueva persona con correo: {}", dto.getCorreo());

        if (personaDAO.findById(dto.getCorreo()).isPresent()) {
            throw new RecursoDuplicadoException("Ya existe una persona registrada con el correo: " + dto.getCorreo());
        }

        validarPersona(dto);
        PersonaDto creada = personaDAO.save(dto);
        log.info("Persona creada exitosamente: {}", creada.getCorreo());
        return creada;
    }

    @Transactional(readOnly = true)
    public PersonaDto findById(String correo) {
        log.info("Buscando persona por correo: {}", correo);
        return personaDAO.findById(correo)
                .orElseThrow(() -> new RecursoNoEncontradoException("Persona no encontrada con correo: " + correo));
    }

    @Transactional(readOnly = true)
    public PersonaDto loguear(String correo, String password) {
        log.info("Intentando login para: {}", correo);
        PersonaDto persona = personaDAO.findById(correo)
                .orElseThrow(() -> new IllegalStateException("No existe una persona registrada con el correo: " + correo));

        if (!persona.getPassword().equals(password)) {
            throw new IllegalStateException("Contraseña incorrecta");
        }
        return persona;
    }

    @Transactional(readOnly = true)
    public List<PersonaDto> findAll() {
        log.info("Obteniendo todas las personas");
        return personaDAO.findAll();
    }

    public void deletePersona(String correo) {
        log.info("Eliminando persona: {}", correo);
        // Validamos si existe
        findById(correo);
        boolean deleted = personaDAO.delete(correo);
        if (!deleted) {
            throw new RuntimeException("Error inesperado al eliminar la persona con correo: " + correo);
        }
        log.info("Persona eliminada exitosamente: {}", correo);
    }

    public PersonaDto update(String correo, PersonaDto updateDTO) {
        log.info("Actualizando persona: {}", correo);

        if (!personaDAO.findById(correo).isPresent()) {
            throw new RecursoNoEncontradoException("Persona no encontrada con correo: " + correo);
        }

        PersonaDto updated = personaDAO.update(correo, updateDTO)
                .orElseThrow(() -> new RuntimeException("Error inesperado al actualizar la persona"));

        log.info("Persona actualizada exitosamente: {}", correo);
        return updated;
    }

    private void validarPersona(PersonaDto dto) {
        if (dto.getCorreo() == null || dto.getCorreo().trim().isEmpty()) {
            throw new IllegalArgumentException("El correo electronico es obligatorio");
        }
        if (!dto.getCorreo().contains("@")) {
            throw new IllegalArgumentException("El formato del correo electronico no es valido");
        }
        if (dto.getPassword() == null || dto.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña es obligatoria");
        }
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
    }
}
