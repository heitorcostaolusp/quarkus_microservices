package com.procergs.apm.resource.professor;

import com.procergs.apm.client.ProfessorClient;
import com.procergs.apm.domain.professor.ProfessorDto;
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

@Path("/professores")
@Tag(name = "Professores")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ProfessorGatewayResource {

    @Inject
    @RestClient
    ProfessorClient professorClient;

    @GET
    @Path("/{id}")
    @RolesAllowed("APM:PROFESSOR:CONSULTAR")
    @Operation(summary = "Consulta professor por ID")
    public ProfessorDto consultaPorId(@PathParam("id") Long id) {
        return professorClient.consultaPorId(id);
    }

    @POST
    @RolesAllowed("APM:PROFESSOR:NOVO")
    @Operation(summary = "Inclui novo professor")
    public Response inclui(ProfessorDto professor) {
        return professorClient.inclui(professor);
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("APM:PROFESSOR:EDITAR")
    @Operation(summary = "Altera dados do professor")
    public Response altera(@PathParam("id") Long id, ProfessorDto professor) {
        return professorClient.altera(id, professor);
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("APM:PROFESSOR:EXCLUIR")
    @Operation(summary = "Exclui professor")
    public Response exclui(@PathParam("id") Long id) {
        return professorClient.exclui(id);
    }

    @GET
    @RolesAllowed("APM:PROFESSOR:CONSULTAR")
    @Operation(summary = "Lista professores com paginação")
    public PaginatedResponse<ProfessorDto> lista(
            @QueryParam("pagina") @DefaultValue("1") int pagina,
            @QueryParam("tamanhoPagina") @DefaultValue("10") int tamanhoPagina,
            @QueryParam("asc") @DefaultValue("true") boolean asc,
            @QueryParam("nomeProf") String nomeProf,
            @QueryParam("disciplina") String disciplina,
            @QueryParam("email") String email) {
        return professorClient.lista(pagina, tamanhoPagina, asc, nomeProf, disciplina, email);
    }
}