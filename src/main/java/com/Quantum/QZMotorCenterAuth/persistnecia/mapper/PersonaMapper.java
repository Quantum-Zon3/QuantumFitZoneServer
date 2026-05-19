package com.Quantum.QZMotorCenterAuth.persistnecia.mapper;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.PersonaDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Persona;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.WARN)
public interface PersonaMapper {

    PersonaDto toDto(Persona persona);

    List<PersonaDto> toDtos(List<Persona> personas);

    Persona toEntity(PersonaDto dto);

    @Mapping(target = "correo", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(PersonaDto dto, @MappingTarget Persona persona);
}
