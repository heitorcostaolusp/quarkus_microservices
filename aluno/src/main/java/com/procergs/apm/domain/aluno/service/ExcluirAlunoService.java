package com.procergs.apm.domain.aluno.service;

import com.procergs.apm.domain.aluno.AlunoRepository;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Slf4j
public class ExcluirAlunoService {

    @Inject
    AlunoRepository repository;

    /*
     * Exclui um aluno pelo seu ID.
     */
    @Transactional
    public void executa(Long id) {
        log.info("Excluindo aluno: " + id);
        repository.deleteById(id);
    }
}
