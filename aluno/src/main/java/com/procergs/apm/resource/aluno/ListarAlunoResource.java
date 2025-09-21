package com.procergs.apm.resource.aluno;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.aluno.AlunoDto.AlunoViews;
import com.procergs.apm.domain.aluno.service.ListarAlunoService;
import com.procergs.quarkus.infra.util.entity.PaginatedResponse;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/alunos")
@Tag(name = "Alunos")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ListarAlunoResource {

    @Inject
    ListarAlunoService service;

    @GET
    @RolesAllowed("APM:ALUNO:CONSULTAR")
    @Operation(summary = "Lista todos os alunos")
    @JsonView(AlunoViews.ListaView.class)
    public PaginatedResponse<AlunoDto> lista(@QueryParam("pagina") @DefaultValue("1") int pagina,
            @QueryParam("tamanhoPagina") @DefaultValue("10") int tamanhoPagina,
            @QueryParam("asc") @DefaultValue("true") boolean asc,
            @QueryParam("propriedade") String propriedade, 
            @QueryParam("nome") String nome,
            @QueryParam("matricula") String matricula) {

        return service.executa(pagina, tamanhoPagina, asc, nome, matricula, propriedade);
    }
}
