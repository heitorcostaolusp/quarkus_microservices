package com.procergs.apm.resource.turma;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.turma.TurmaDto;
import com.procergs.apm.domain.turma.TurmaDto.TurmaViews;
import com.procergs.apm.domain.turma.service.ConsultarTurmaService;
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

@Path("/turmas")
@Tag(name = "Turmas")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ConsultarTurmaResource {

    @Inject
    ConsultarTurmaService service;

    @GET
    @Path("{id}")
    @RolesAllowed("APM:TURMA:CONSULTAR")
    @Operation(summary = "Consulta uma turma pelo seu ID")
    @JsonView(TurmaViews.ConsultaView.class)
    public TurmaDto consultaPorId(@PathParam("id") Long id) {
        return service.executa(id);
    }
}