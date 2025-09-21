package com.procergs.apm.resource.turma;

import com.procergs.apm.domain.turma.service.ExcluirTurmaService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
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
public class ExcluirTurmaResource {

    @Inject
    ExcluirTurmaService service;

    @DELETE
    @Path("{id}")
    @RolesAllowed("APM:TURMA:EXCLUIR")
    @Operation(summary = "Exclui uma turma pelo ID")
    public Response exclui(@PathParam("id") Long id) {
        service.executa(id);
        return Response.noContent().build();
    }
}