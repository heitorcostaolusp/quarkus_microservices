package com.procergs.apm.domain.professor.service;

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
public class ExcluirProfessorService {

    @Inject
    ProfessorRepository repository;

    @Transactional
    public void executa(Long id) {
        log.info("Excluindo professor: " + id);

        if (!repository.deleteById(id)) {
            throw new RestException(Status.NOT_FOUND.getStatusCode(),
                    Bundle.get("professor.nao.encontrado"));
        }
    }
}