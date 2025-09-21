package com.procergs.apm.domain.turma.service;

import com.procergs.apm.domain.turma.TurmaDto;
import com.procergs.apm.domain.turma.TurmaEntity;
import com.procergs.apm.domain.turma.TurmaMapper;
import com.procergs.apm.domain.turma.TurmaRepository;
import com.procergs.quarkus.infra.exception.RestException;
import com.procergs.quarkus.infra.message.Bundle;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response.Status;

@ApplicationScoped
@Slf4j
public class IncluirTurmaService {

    @Inject
    TurmaRepository repository;

    @Inject
    TurmaMapper mapper;

    @Transactional
    public TurmaDto executa(TurmaDto dto) {
        log.info("Incluindo turma: " + dto.getCodigo());

        if (repository.stream("codigo", dto.getCodigo()).findAny().isPresent()) {
            throw new RestException(Status.BAD_REQUEST.getStatusCode(), 
                Bundle.get("turma.ja.existe", dto.getCodigo()));
        }

        TurmaEntity entity = mapper.toEntity(dto);
        repository.persistAndFlush(entity);

        return mapper.toModel(entity);
    }
}