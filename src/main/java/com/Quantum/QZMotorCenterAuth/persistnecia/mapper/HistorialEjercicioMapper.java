package com.Quantum.QZMotorCenterAuth.persistnecia.mapper;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.HistorialEjercicioDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.HistorialEjercicio;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.WARN)
public interface HistorialEjercicioMapper {

    HistorialEjercicioDto toDto(HistorialEjercicio entity);

    List<HistorialEjercicioDto> toDtos(List<HistorialEjercicio> entities);

    HistorialEjercicio toEntity(HistorialEjercicioDto dto);

    @Mapping(target = "idHistorialEjercicio", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(HistorialEjercicioDto dto, @MappingTarget HistorialEjercicio entity);
}
