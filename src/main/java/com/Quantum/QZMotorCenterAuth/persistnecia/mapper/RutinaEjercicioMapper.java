package com.Quantum.QZMotorCenterAuth.persistnecia.mapper;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.RutinaEjercicioDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.RutinaEjercicio;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.WARN)
public interface RutinaEjercicioMapper {

    RutinaEjercicioDto toDto(RutinaEjercicio entity);

    List<RutinaEjercicioDto> toDtos(List<RutinaEjercicio> entities);

    RutinaEjercicio toEntity(RutinaEjercicioDto dto);

    @Mapping(target = "idRutinaEjercicio", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(RutinaEjercicioDto dto, @MappingTarget RutinaEjercicio entity);
}
