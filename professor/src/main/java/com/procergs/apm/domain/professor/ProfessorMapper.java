package com.procergs.apm.domain.professor;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface ProfessorMapper {
    ProfessorDto toModel(ProfessorEntity entity);
    
    ProfessorEntity toEntity(ProfessorDto dto);
}