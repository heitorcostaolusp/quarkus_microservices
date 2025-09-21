package com.procergs.apm.domain.professor.service;

import com.procergs.apm.domain.professor.ProfessorDto;
import com.procergs.apm.domain.professor.ProfessorMapper;
import com.procergs.apm.domain.professor.ProfessorRepository;
import com.procergs.quarkus.infra.exception.NotFoundException;
import com.procergs.quarkus.infra.message.Bundle;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Slf4j
@Transactional(Transactional.TxType.SUPPORTS)
public class ConsultarProfessorService {

    @Inject
    ProfessorRepository repository;

    @Inject
    ProfessorMapper mapper;

    public ProfessorDto executa(Long id) {
        log.info("Consultando professor: " + id);
        return repository.findByIdOptional(id).map(mapper::toModel)
                .orElseThrow(() -> new NotFoundException(Bundle.get("professor.nao.encontrado")));
    }
}