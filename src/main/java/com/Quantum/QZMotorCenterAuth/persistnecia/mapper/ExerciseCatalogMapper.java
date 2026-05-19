package com.Quantum.QZMotorCenterAuth.persistnecia.mapper;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.ExerciseCatalogDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.ExerciseCatalog;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.WARN)
public interface ExerciseCatalogMapper {

    ExerciseCatalogDto toDto(ExerciseCatalog entity);

    List<ExerciseCatalogDto> toDtos(List<ExerciseCatalog> entities);

    ExerciseCatalog toEntity(ExerciseCatalogDto dto);

    @Mapping(target = "idExercise", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(ExerciseCatalogDto dto, @MappingTarget ExerciseCatalog entity);
}
