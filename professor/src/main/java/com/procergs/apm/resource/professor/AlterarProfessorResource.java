package com.procergs.apm.resource.professor;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.professor.ProfessorDto;
import com.procergs.apm.domain.professor.ProfessorDto.ProfessorViews;
import com.procergs.apm.domain.professor.service.AlterarProfessorService;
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

@Path("/professores")
@Tag(name = "Professores")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AlterarProfessorResource {

    @Inject
    AlterarProfessorService service;

    @PUT
    @Path("{id}")
    @RolesAllowed("APM:PROFESSOR:EDITAR")
    @Operation(summary = "Altera dados do Professor")
    
    public Response altera(@PathParam("id") Long id, @JsonView(ProfessorViews.IncluiView.class) ProfessorDto professor) {
        service.executa(id, professor);
        return Response.noContent().build();
    }
}