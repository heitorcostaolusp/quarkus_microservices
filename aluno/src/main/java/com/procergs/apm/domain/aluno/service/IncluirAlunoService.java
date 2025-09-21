package com.procergs.apm.domain.aluno.service;

import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.aluno.AlunoEntity;
import com.procergs.apm.domain.aluno.AlunoMapper;
import com.procergs.apm.domain.aluno.AlunoRepository;
import com.procergs.quarkus.infra.exception.RestException;
import com.procergs.quarkus.infra.message.Bundle;
import com.procergs.quarkus.infra.security.lru.CacheManager;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response.Status;

@ApplicationScoped
@Slf4j
public class IncluirAlunoService {

    @Inject
    CacheManager cacheManager;

    @Inject
    AlunoRepository repository;

    @Inject
    AlunoMapper mapper;

    /*
     * Inclui um novo aluno no sistema.
     * 
     * Nesse caso, também é necessário incluir as informações de controle, como a data de inclusão e
     * o usuário que incluiu o registro.
     * 
     */
    @Transactional
    public AlunoDto executa(AlunoDto dto) {
        log.info("Incluindo aluno: " + dto.getNome());

        if (repository.stream("matricula", dto.getMatricula()).findAny().isPresent()) {
            throw new RestException(Status.BAD_REQUEST.getStatusCode(), 
                Bundle.get("aluno.ja.existe", dto.getMatricula()));
        }

        AlunoEntity ed = mapper.toEntity(dto);
        repository.persistAndFlush(ed);

        return mapper.toModel(ed);
    }
}
