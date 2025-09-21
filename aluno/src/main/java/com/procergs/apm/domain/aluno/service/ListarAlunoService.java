package com.procergs.apm.domain.aluno.service;

import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.aluno.AlunoMapper;
import com.procergs.apm.domain.aluno.AlunoRepository;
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
public class ListarAlunoService {

    @Inject
    AlunoRepository repository;

    @Inject
    AlunoMapper mapper;

    /*
     * Lista os alunos registrados no sistema, retornando um objeto paginado contendo as informações
     * necessárias para realização da paginação e uma lista com as informações dos alunos.
     */
    public PaginatedResponse<AlunoDto> executa(int pagina, int tamanhoPagina, boolean asc,
            String nome, String matricula, String propriedade) {
        log.info("Listando alunos.");

        long totalEntidades = repository.count();
        int qntPagina = (int) Math.ceil((double) totalEntidades / tamanhoPagina);

        if (pagina > qntPagina || pagina < 1) {
            throw new RestException(Status.BAD_REQUEST.getStatusCode(),
                    Bundle.get("pagina.fora.intervalo", qntPagina));
        }

        List<AlunoDto> entities =
                mapper.toListModel(repository.listaPaginadaComFiltrosOrdenacao(pagina,
                        tamanhoPagina, asc, nome, matricula, propriedade));

        return new PaginatedResponse<>(totalEntidades, pagina, tamanhoPagina, qntPagina, asc,
                entities);
    }
}
