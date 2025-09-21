package com.procergs.apm.domain.aluno;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface AlunoMapper {

    AlunoDto toModel(AlunoEntity entity);

    AlunoEntity toEntity(AlunoDto model);

    List<AlunoDto> toListModel(List<AlunoEntity> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuarioInclusao", ignore = true)
    @Mapping(target = "dataInclusao", ignore = true)
    @Mapping(target = "ipInclusao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    @Mapping(target = "ipAtualizacao", ignore = true)
    @Mapping(target = "usuarioAtualizacao", ignore = true)
    void updateEntityFromDTO(AlunoDto dto, @MappingTarget AlunoEntity entity);
}
