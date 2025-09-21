package com.procergs.apm.resource.aluno;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.aluno.AlunoDto.AlunoViews;
import com.procergs.apm.domain.aluno.service.ConsultarAlunoService;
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

@Path("/alunos")
@Tag(name = "Alunos")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ConsultarAlunoResource {

    @Inject
    ConsultarAlunoService service;

    @GET
    @Path("{id}")
    @RolesAllowed("APM:ALUNO:CONSULTAR")
    @Operation(summary = "Consulta um aluno pelo seu ID")
    @JsonView(AlunoViews.ConsultaView.class)
    public AlunoDto consultaPorId(@PathParam("id") Long id) {
        return service.executa(id);
    }
}
