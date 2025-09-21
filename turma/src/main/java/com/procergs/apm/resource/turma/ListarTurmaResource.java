package com.procergs.apm.resource.turma;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.turma.TurmaDto.TurmaViews;
import com.procergs.apm.domain.turma.service.ListarTurmaService;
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

@Path("/turmas")
@Tag(name = "Turmas")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ListarTurmaResource {

    @Inject
    ListarTurmaService service;

    @GET
    @RolesAllowed("APM:TURMA:CONSULTAR")
    @Operation(summary = "Lista turmas com paginação")
    @JsonView(TurmaViews.ListaView.class)
    public PaginatedResponse lista(
            @QueryParam("pagina") @DefaultValue("1") int pagina,
            @QueryParam("tamanhoPagina") @DefaultValue("10") int tamanhoPagina,
            @QueryParam("asc") @DefaultValue("true") boolean asc,
            @QueryParam("codigo") String codigo,
            @QueryParam("nome") String nome) {
        return service.executa(pagina, tamanhoPagina, asc, codigo, nome);
    }
}