package com.procergs.apm.resource.aluno;

import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.aluno.AlunoDto.AlunoViews;
import com.procergs.apm.domain.aluno.service.IncluirAlunoService;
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

@Path("/alunos")
@Tag(name = "Alunos")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class IncluirAlunoResource {

    @Inject
    IncluirAlunoService service;

    @Context
    UriInfo uriInfo;

    @POST
    @RolesAllowed("APM:ALUNO:NOVO")
    @Operation(summary = "Inclui um novo aluno")
    public Response inclui( @JsonView(AlunoViews.IncluiView.class) AlunoDto aluno) {
        var dto = service.executa(aluno);
        return Response.created(URI.create(String.format("%s/%d", uriInfo.getPath(), dto.getId())))
                .entity(dto).build();
    }

}
