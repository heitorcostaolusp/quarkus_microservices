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
public class AlterarTurmaService {

    @Inject
    TurmaRepository repository;

    @Inject
    TurmaMapper mapper;

    @Transactional
    public TurmaEntity executa(Long id, TurmaDto dto) {
        log.info("Alterando turma: " + id);

        TurmaEntity entity = repository.findById(id);

        if (entity == null) {
            throw new RestException(Status.NOT_FOUND.getStatusCode(),
                    Bundle.get("turma.nenhuma.encontrada"));
        }

        entity.setCodigo(dto.getCodigo());
        entity.setNome(dto.getNome());
        entity.setProfessorId(dto.getProfessorId());
        entity.setAlunosIds(dto.getAlunosIds());
        
        repository.persistAndFlush(entity);
        return entity;
    }
}