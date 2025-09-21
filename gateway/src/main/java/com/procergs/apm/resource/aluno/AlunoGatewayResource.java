package com.procergs.apm.resource.aluno;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.client.AlunoClient;
import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.aluno.AlunoDto.AlunoViews;
import com.procergs.quarkus.infra.util.entity.PaginatedResponse;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/alunos")
@Tag(name = "Alunos")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AlunoGatewayResource {

    @Inject
    @RestClient
    AlunoClient alunoClient;

    @GET
    @Path("/{id}")
    @RolesAllowed("APM:ALUNO:CONSULTAR")
    @Operation(summary = "Consulta um aluno pelo seu ID")
    @JsonView(AlunoViews.ConsultaView.class)
    public AlunoDto consultaPorId(@PathParam("id") Long id) {
        return alunoClient.consultaPorId(id);
    }

    @POST
    @RolesAllowed("APM:ALUNO:NOVO")
    @Operation(summary = "Inclui novo aluno")
    @JsonView(AlunoViews.ConsultaView.class)
    public Response inclui(@JsonView(AlunoViews.IncluiView.class) AlunoDto aluno) {
        return alunoClient.inclui(aluno);
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("APM:ALUNO:EDITAR")
    @Operation(summary = "Altera dados do aluno")
    @JsonView(AlunoViews.ConsultaView.class)
    public Response altera(@PathParam("id") Long id, @JsonView(AlunoViews.IncluiView.class) AlunoDto aluno) {
        return alunoClient.altera(id, aluno);
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("APM:ALUNO:EXCLUIR")
    @Operation(summary = "Exclui aluno")
    public Response exclui(@PathParam("id") Long id) {
        return alunoClient.exclui(id);
    }

    @GET
    @RolesAllowed("APM:ALUNO:CONSULTAR")
    @Operation(summary = "Lista alunos com paginação")
    @JsonView(AlunoViews.ConsultaView.class)
    public PaginatedResponse<AlunoDto> lista(
            @QueryParam("pagina") int pagina,
            @QueryParam("tamanhoPagina") int tamanhoPagina,
            @QueryParam("asc") boolean asc,
            @QueryParam("nomeAlu") String nomeAlu,
            @QueryParam("versao") Integer versao,
            @QueryParam("propriedade") String propriedade) {
        return alunoClient.lista(pagina, tamanhoPagina, asc, nomeAlu, versao, propriedade);
    }
}