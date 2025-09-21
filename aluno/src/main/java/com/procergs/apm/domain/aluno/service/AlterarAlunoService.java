package com.procergs.apm.domain.aluno.service;

import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.aluno.AlunoEntity;
import com.procergs.apm.domain.aluno.AlunoMapper;
import com.procergs.apm.domain.aluno.AlunoRepository;
import com.procergs.quarkus.infra.exception.RestException;
import com.procergs.quarkus.infra.message.Bundle;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response.Status;

@ApplicationScoped
@Slf4j
public class AlterarAlunoService {

    @Inject
    AlunoRepository repository;

    @Inject
    AlunoMapper mapper;

    /*
     * Consulta um aluno pelo seu ID e, caso exista, altera as suas informações.
     */
    @Transactional
    public AlunoEntity executa(Long id, AlunoDto dto) {
        log.info("Alterando aluno: " + id);

        AlunoEntity entity = repository.findById(id);

        if (entity == null) {
            throw new RestException(Status.NOT_FOUND.getStatusCode(),
                    Bundle.get("aluno.nenhum.encontrado"));
        }

        mapper.updateEntityFromDTO(dto, entity);
        repository.persistAndFlush(entity);
        return entity;
    }
}
