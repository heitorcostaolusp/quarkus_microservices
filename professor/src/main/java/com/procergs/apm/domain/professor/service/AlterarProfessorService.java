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
public class AlterarProfessorService {

    @Inject
    ProfessorRepository repository;

    @Inject
    ProfessorMapper mapper;

    @Transactional
    public ProfessorEntity executa(Long id, ProfessorDto dto) {
        log.info("Alterando professor: " + id);

        ProfessorEntity entity = repository.findById(id);

        if (entity == null) {
            throw new RestException(Status.NOT_FOUND.getStatusCode(),
                    Bundle.get("professor.nenhum.encontrado"));
        }

        entity.setNome(dto.getNome());
        entity.setMatricula(dto.getMatricula());
        entity.setEmail(dto.getEmail());
        entity.setEspecialidade(dto.getEspecialidade());
        
        repository.persistAndFlush(entity);
        return entity;
    }
}