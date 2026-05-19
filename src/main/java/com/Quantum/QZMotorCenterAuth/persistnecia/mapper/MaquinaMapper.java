package com.Quantum.QZMotorCenterAuth.persistnecia.mapper;

import com.Quantum.QZMotorCenterAuth.persistnecia.dto.MaquinaDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Maquina;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.WARN)
public interface MaquinaMapper {

    MaquinaDto toDto(Maquina maquina);

    List<MaquinaDto> toDtos(List<Maquina> maquinas);

    Maquina toEntity(MaquinaDto dto);

    @Mapping(target = "idMaquina", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(MaquinaDto dto, @MappingTarget Maquina maquina);
}
