package com.Quantum.QZMotorCenterAuth.persistnecia.repositorio;

import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, String> {
    Optional<Persona> findByCorreo(String correo);
}
