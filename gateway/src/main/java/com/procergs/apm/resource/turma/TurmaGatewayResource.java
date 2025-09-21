package com.procergs.apm.resource.turma;

import com.procergs.apm.client.TurmaClient;
import com.procergs.apm.domain.turma.TurmaDto;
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

@Path("/turmas")
@Tag(name = "Turmas")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TurmaGatewayResource {

    @Inject
    @RestClient
    TurmaClient turmaClient;

    @GET
    @Path("/{id}")
    @RolesAllowed("APM:TURMA:CONSULTAR")
    @Operation(summary = "Consulta turma por ID")
    public TurmaDto consultaPorId(@PathParam("id") Long id) {
        return turmaClient.consultaPorId(id);
    }

    @POST
    @RolesAllowed("APM:TURMA:NOVO")
    @Operation(summary = "Inclui nova turma")
    public Response inclui(TurmaDto turma) {
        return turmaClient.inclui(turma);
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("APM:TURMA:EDITAR")
    @Operation(summary = "Altera dados da turma")
    public Response altera(@PathParam("id") Long id, TurmaDto turma) {
        return turmaClient.altera(id, turma);
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("APM:TURMA:EXCLUIR")
    @Operation(summary = "Exclui turma")
    public Response exclui(@PathParam("id") Long id) {
        return turmaClient.exclui(id);
    }

    @GET
    @RolesAllowed("APM:TURMA:CONSULTAR")
    @Operation(summary = "Lista turmas com paginação")
    public PaginatedResponse<TurmaDto> lista(
            @QueryParam("pagina") @DefaultValue("1") int pagina,
            @QueryParam("tamanhoPagina") @DefaultValue("10") int tamanhoPagina,
            @QueryParam("asc") @DefaultValue("true") boolean asc,
            @QueryParam("nomeTurma") String nomeTurma,
            @QueryParam("periodo") String periodo,
            @QueryParam("ano") Integer ano) {
        return turmaClient.lista(pagina, tamanhoPagina, asc, nomeTurma, periodo, ano);
    }
}