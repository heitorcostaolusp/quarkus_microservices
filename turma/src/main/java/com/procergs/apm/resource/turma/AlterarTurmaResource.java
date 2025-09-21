package com.procergs.apm.resource.turma;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.turma.TurmaDto;
import com.procergs.apm.domain.turma.TurmaDto.TurmaViews;
import com.procergs.apm.domain.turma.service.AlterarTurmaService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/turmas")
@Tag(name = "Turmas")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AlterarTurmaResource {

    @Inject
    AlterarTurmaService service;

    @PUT
    @Path("{id}")
    @RolesAllowed("APM:TURMA:EDITAR")
    @Operation(summary = "Altera dados da Turma")
    
    public Response altera(@PathParam("id") Long id, @JsonView(TurmaViews.IncluiView.class) TurmaDto turma) {
        service.executa(id, turma);
        return Response.noContent().build();
    }
}