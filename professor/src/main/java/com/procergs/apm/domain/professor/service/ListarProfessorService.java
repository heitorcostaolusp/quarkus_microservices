package com.procergs.apm.domain.professor.service;

import java.util.List;

import com.procergs.apm.domain.professor.ProfessorDto;
import com.procergs.apm.domain.professor.ProfessorEntity;
import com.procergs.apm.domain.professor.ProfessorMapper;
import com.procergs.apm.domain.professor.ProfessorRepository;
import com.procergs.quarkus.infra.exception.RestException;
import com.procergs.quarkus.infra.message.Bundle;
import com.procergs.quarkus.infra.util.entity.PaginatedResponse;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response.Status;
import lombok.extern.slf4j.Slf4j;

@ApplicationScoped
@Slf4j
@Transactional(Transactional.TxType.SUPPORTS)
public class ListarProfessorService {

    @Inject
    ProfessorRepository repository;

    @Inject
    ProfessorMapper mapper;

    public PaginatedResponse<ProfessorDto> executa(int pagina, int tamanhoPagina, boolean asc,
            String nome, String matricula, String especialidade) {
        log.info("Listando professores.");

        long totalEntidades = repository.count();
        int qntPagina = (int) Math.ceil((double) totalEntidades / tamanhoPagina);

        if (pagina > qntPagina || pagina < 1) {
            throw new RestException(Status.BAD_REQUEST.getStatusCode(),
                    Bundle.get("pagina.fora.intervalo", qntPagina));
        }

        List<ProfessorEntity> entities = repository.findAll().page(pagina - 1, tamanhoPagina).list();
        List<ProfessorDto> dtos = entities.stream().map(mapper::toModel).toList();

        return new PaginatedResponse<>(totalEntidades, pagina, tamanhoPagina, qntPagina, asc, dtos);
    }
}