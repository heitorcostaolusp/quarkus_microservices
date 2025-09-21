package com.procergs.apm.resource.professor;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.professor.ProfessorDto;
import com.procergs.apm.domain.professor.ProfessorDto.ProfessorViews;
import com.procergs.apm.domain.professor.service.ConsultarProfessorService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/professores")
@Tag(name = "Professores")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ConsultarProfessorResource {

    @Inject
    ConsultarProfessorService service;

    @GET
    @Path("{id}")
    @RolesAllowed("APM:PROFESSOR:CONSULTAR")
    @Operation(summary = "Consulta um professor pelo seu ID")
    @JsonView(ProfessorViews.ConsultaView.class)
    public ProfessorDto consultaPorId(@PathParam("id") Long id) {
        return service.executa(id);
    }
}