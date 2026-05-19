package com.Quantum.QZMotorCenterAuth.persistnecia.mapper;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.EjercicioDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Ejercicio;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.WARN)
public interface EjercicioMapper {

    @Mapping(target = "series", ignore = true)
    EjercicioDto toDto(Ejercicio entity);

    @Mapping(target = "series", ignore = true)
    List<EjercicioDto> toDtos(List<Ejercicio> entities);

    Ejercicio toEntity(EjercicioDto dto);

    @Mapping(target = "idEjercicio", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(EjercicioDto dto, @MappingTarget Ejercicio entity);
}
