package com.Quantum.QZMotorCenterAuth.persistnecia.mapper;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.SerieDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Serie;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.WARN)
public interface SerieMapper {

    SerieDto toDto(Serie entity);

    List<SerieDto> toDtos(List<Serie> entities);

    Serie toEntity(SerieDto dto);

    @Mapping(target = "idSerie", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(SerieDto dto, @MappingTarget Serie entity);
}
