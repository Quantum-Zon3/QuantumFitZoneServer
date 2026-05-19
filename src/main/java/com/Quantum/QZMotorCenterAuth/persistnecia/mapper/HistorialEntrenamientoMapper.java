package com.Quantum.QZMotorCenterAuth.persistnecia.mapper;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.HistorialEntrenamientoDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.HistorialEntrenamiento;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.WARN)
public interface HistorialEntrenamientoMapper {

    HistorialEntrenamientoDto toDto(HistorialEntrenamiento entity);

    List<HistorialEntrenamientoDto> toDtos(List<HistorialEntrenamiento> entities);

    HistorialEntrenamiento toEntity(HistorialEntrenamientoDto dto);

    @Mapping(target = "idHistorial", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(HistorialEntrenamientoDto dto, @MappingTarget HistorialEntrenamiento entity);
}
