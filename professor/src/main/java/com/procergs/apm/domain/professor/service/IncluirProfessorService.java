package com.procergs.apm.domain.professor.service;

import com.procergs.apm.domain.professor.ProfessorDto;
import com.procergs.apm.domain.professor.ProfessorEntity;
import com.procergs.apm.domain.professor.ProfessorMapper;
import com.procergs.apm.domain.professor.ProfessorRepository;
import com.procergs.quarkus.infra.exception.RestException;
import com.procergs.quarkus.infra.message.Bundle;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response.Status;

@ApplicationScoped
@Slf4j
public class IncluirProfessorService {

    @Inject
    ProfessorRepository repository;

    @Inject
    ProfessorMapper mapper;

    @Transactional
    public ProfessorDto executa(ProfessorDto dto) {
        log.info("Incluindo professor: " + dto.getNome());

        if (repository.stream("matricula", dto.getMatricula()).findAny().isPresent()) {
            throw new RestException(Status.BAD_REQUEST.getStatusCode(), 
                Bundle.get("professor.ja.existe", dto.getMatricula()));
        }

        ProfessorEntity entity = mapper.toEntity(dto);
        repository.persistAndFlush(entity);

        return mapper.toModel(entity);
    }
}