package com.Quantum.QZMotorCenterAuth.persistnecia.mapper;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.RutinaDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Rutina;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.WARN)
public interface RutinaMapper {

    RutinaDto toDto(Rutina rutina);

    List<RutinaDto> toDtos(List<Rutina> rutinas);

    Rutina toEntity(RutinaDto dto);

    @Mapping(target = "idRutina", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(RutinaDto dto, @MappingTarget Rutina rutina);
}
