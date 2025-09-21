package com.procergs.apm.resource.professor;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.professor.ProfessorDto;
import com.procergs.apm.domain.professor.ProfessorDto.ProfessorViews;
import com.procergs.apm.domain.professor.service.IncluirProfessorService;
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

@Path("/professores")
@Tag(name = "Professores")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class IncluirProfessorResource {

    @Inject
    IncluirProfessorService service;

    @Context
    UriInfo uriInfo;

    @POST
    @RolesAllowed("APM:PROFESSOR:NOVO")
    @Operation(summary = "Inclui um novo professor")
    public Response inclui(@JsonView(ProfessorViews.IncluiView.class) ProfessorDto professor) {
        var dto = service.executa(professor);
        return Response.created(URI.create(String.format("%s/%d", uriInfo.getPath(), dto.getId())))
                .entity(dto).build();
    }
}