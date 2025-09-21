package com.procergs.apm.resource.professor;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.professor.ProfessorDto.ProfessorViews;
import com.procergs.apm.domain.professor.service.ListarProfessorService;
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

@Path("/professores")
@Tag(name = "Professores")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ListarProfessorResource {

    @Inject
    ListarProfessorService service;

    @GET
    @RolesAllowed("APM:PROFESSOR:CONSULTAR")
    @Operation(summary = "Lista professores com paginação")
    @JsonView(ProfessorViews.ListaView.class)
    public PaginatedResponse lista(
            @QueryParam("pagina") @DefaultValue("1") int pagina,
            @QueryParam("tamanhoPagina") @DefaultValue("10") int tamanhoPagina,
            @QueryParam("asc") @DefaultValue("true") boolean asc,
            @QueryParam("nome") String nome,
            @QueryParam("matricula") String matricula,
            @QueryParam("especialidade") String especialidade) {
        return service.executa(pagina, tamanhoPagina, asc, nome, matricula, especialidade);
    }
}