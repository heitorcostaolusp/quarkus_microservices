package com.procergs.apm.resource.turma;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.turma.TurmaDto;
import com.procergs.apm.domain.turma.TurmaDto.TurmaViews;
import com.procergs.apm.domain.turma.service.IncluirTurmaService;
import java.net.URI;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("/turmas")
@Tag(name = "Turmas")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class IncluirTurmaResource {

    @Inject
    IncluirTurmaService service;

    @Context
    UriInfo uriInfo;

    @POST
    @RolesAllowed("APM:TURMA:NOVO")
    @Operation(summary = "Inclui uma nova turma")
    public Response inclui(@JsonView(TurmaViews.IncluiView.class) TurmaDto turma) {
        var dto = service.executa(turma);
        return Response.created(URI.create(String.format("%s/%d", uriInfo.getPath(), dto.getId())))
                .entity(dto).build();
    }
}