package com.procergs.apm.resource.aluno;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.aluno.AlunoDto.AlunoViews;
import com.procergs.apm.domain.aluno.service.AlterarAlunoService;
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

@Path("/alunos")
@Tag(name = "Alunos")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AlterarAlunoResource {

    @Inject
    AlterarAlunoService service;

    @PUT
    @Path("{id}")
    @RolesAllowed("APM:ALUNO:EDITAR")
    @Operation(summary = "Altera dados do Aluno")
    
    public Response altera(@PathParam("id") Long id, @JsonView(AlunoViews.IncluiView.class) AlunoDto aluno) {
        service.executa(id, aluno);
        return Response.noContent().build();
    }
}
