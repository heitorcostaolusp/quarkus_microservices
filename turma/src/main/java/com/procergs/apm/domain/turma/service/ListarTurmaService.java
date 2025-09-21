package com.procergs.apm.domain.turma.service;

import com.procergs.apm.domain.turma.TurmaDto;
import com.procergs.apm.domain.turma.TurmaEntity;
import com.procergs.apm.domain.turma.TurmaMapper;
import com.procergs.apm.domain.turma.TurmaRepository;
import com.procergs.quarkus.infra.exception.RestException;
import com.procergs.quarkus.infra.message.Bundle;
import com.procergs.quarkus.infra.util.entity.PaginatedResponse;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response.Status;

@ApplicationScoped
@Slf4j
@Transactional(Transactional.TxType.SUPPORTS)
public class ListarTurmaService {

    @Inject
    TurmaRepository repository;

    @Inject
    TurmaMapper mapper;

    public PaginatedResponse<TurmaDto> executa(int pagina, int tamanhoPagina, boolean asc,
            String codigo, String nome) {
        log.info("Listando turmas.");

        long totalEntidades = repository.count();
        int qntPagina = (int) Math.ceil((double) totalEntidades / tamanhoPagina);

        if (pagina > qntPagina || pagina < 1) {
            throw new RestException(Status.BAD_REQUEST.getStatusCode(),
                    Bundle.get("pagina.fora.intervalo", qntPagina));
        }

        List<TurmaEntity> entities = repository.findAll().page(pagina - 1, tamanhoPagina).list();
        List<TurmaDto> dtos = entities.stream().map(mapper::toModel).toList();

        return new PaginatedResponse<>(totalEntidades, pagina, tamanhoPagina, qntPagina, asc, dtos);
    }
}