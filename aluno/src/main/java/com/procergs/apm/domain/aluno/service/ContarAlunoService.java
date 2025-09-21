package com.procergs.apm.domain.aluno.service;

import com.procergs.apm.domain.aluno.AlunoRepository;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Slf4j
@Transactional(Transactional.TxType.SUPPORTS)
public class ContarAlunoService {

    @Inject
    AlunoRepository repository;

    /*
     * Consulta a quantidade de alunos registrados.
     */
    public long executa() {
        log.info("Contando alunos");
        return repository.count();
    }
}
