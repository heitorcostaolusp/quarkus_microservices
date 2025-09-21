package com.procergs.apm.domain.turma;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface TurmaMapper {
    TurmaDto toModel(TurmaEntity entity);
    TurmaEntity toEntity(TurmaDto dto);
}