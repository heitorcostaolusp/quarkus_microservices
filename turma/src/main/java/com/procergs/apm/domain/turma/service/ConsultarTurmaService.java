package com.procergs.apm.domain.turma.service;

import com.procergs.apm.domain.turma.TurmaDto;
import com.procergs.apm.domain.turma.TurmaMapper;
import com.procergs.apm.domain.turma.TurmaRepository;
import com.procergs.quarkus.infra.exception.NotFoundException;
import com.procergs.quarkus.infra.message.Bundle;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Slf4j
@Transactional(Transactional.TxType.SUPPORTS)
public class ConsultarTurmaService {

    @Inject
    TurmaRepository repository;

    @Inject
    TurmaMapper mapper;

    public TurmaDto executa(Long id) {
        log.info("Consultando turma: " + id);
        return repository.findByIdOptional(id).map(mapper::toModel)
                .orElseThrow(() -> new NotFoundException(Bundle.get("turma.nao.encontrada")));
    }
}