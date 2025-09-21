package com.procergs.apm.domain.aluno.service;

import com.procergs.apm.domain.aluno.AlunoEntity;
import com.procergs.apm.domain.aluno.AlunoRepository;
import com.procergs.quarkus.infra.exception.RestException;
import com.procergs.quarkus.infra.message.Bundle;
import com.procergs.quarkus.infra.security.lru.CacheManager;
import com.procergs.quarkus.infra.util.entity.MultipartBody;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response.Status;

@ApplicationScoped
@Slf4j
public class ImportarAlunoService {

    @Inject
    CacheManager cacheManager;

    @Inject
    AlunoRepository repository;

    /*
     * Recebe um arquivo no padrão .csv e, para cada linha, insere um registro no banco de dados,
     * retornando a quantidade de itens inseridos.
     */
    @Transactional
    public int executa(MultipartBody data) {
        log.info("Realizando upload de arquivo de alunos");

        if (data.file == null) {
            throw new RestException(Status.BAD_REQUEST.getStatusCode(),
                    Bundle.get("aluno.file.obrigatorio"));
        }

        int quantidade = 0;
        try (InputStreamReader isr = new InputStreamReader(data.file);
                BufferedReader br = new BufferedReader(isr)) {
            String line;

            // Primeira linha com o nome das colunas
            line = br.readLine();

            while ((line = br.readLine()) != null) {
                String[] values = line.split(";");

                // Caso o aluno já esteja cadastrado apenas ignora e tenta o próximo.
                if (repository.find("nome = ?1", values[0]).count() > 0) {
                    log.info("Aluno '" + values[0] + "' já existe no banco de dados. Ignorando...");
                    continue;
                }

                AlunoEntity aluno = AlunoEntity.builder().nome(values[0]).build();

                repository.persistAndFlush(aluno);
                quantidade++;
                log.info("Inserindo aluno '" + values[0] + "' no banco de dados.");
            }

            return quantidade;
        } catch (IOException e) {
            throw new RestException(Status.BAD_REQUEST.getStatusCode(),
                    Bundle.get("aluno.erro.processa.arquivo"));
        }
    }
}
