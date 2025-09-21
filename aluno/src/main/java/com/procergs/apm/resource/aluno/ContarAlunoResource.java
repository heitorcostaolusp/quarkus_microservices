package com.procergs.apm.resource.aluno;

import com.procergs.apm.domain.aluno.service.ContarAlunoService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/alunos")
@Tag(name = "Alunos")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ContarAlunoResource {

    @Inject
    ContarAlunoService service;

    @GET
    @Path("total")
    @PermitAll
    @Operation(summary = "Consulta a quantidade de alunos registrados")
    public Long total() {
        return service.executa();
    }

}
