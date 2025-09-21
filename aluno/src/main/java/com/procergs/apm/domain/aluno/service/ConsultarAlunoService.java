package com.procergs.apm.domain.aluno.service;

import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.aluno.AlunoMapper;
import com.procergs.apm.domain.aluno.AlunoRepository;
import com.procergs.quarkus.infra.exception.NotFoundException;
import com.procergs.quarkus.infra.message.Bundle;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Slf4j
@Transactional(Transactional.TxType.SUPPORTS)
public class ConsultarAlunoService {

    @Inject
    AlunoRepository repository;

    @Inject
    AlunoMapper mapper;

    /*
     * Consulta um aluno pelo seu ID.
     */
    public AlunoDto executa(Long id) {
        log.info("Consultando aluno: " + id);
        return repository.findByIdOptional(id).map(mapper::toModel)
                .orElseThrow(() -> new NotFoundException(Bundle.get("aluno.nao.encontrado")));
    }
}
