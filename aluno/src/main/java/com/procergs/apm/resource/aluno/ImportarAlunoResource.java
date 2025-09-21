package com.procergs.apm.resource.aluno;

import com.procergs.apm.domain.aluno.service.ImportarAlunoService;
import com.procergs.quarkus.infra.util.entity.MultipartBody;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.jboss.resteasy.annotations.providers.multipart.MultipartForm;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/alunos")
@Tag(name = "Alunos")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ImportarAlunoResource {

    @Inject
    ImportarAlunoService service;

    @POST
    @Path("/upload")
    @RolesAllowed("APM:ALUNO:NOVO")
    @Consumes("multipart/form-data")
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
            summary = "Recebe um arquivo no padrão .csv com nomes de alunos e, para cada registro, inclui um novo aluno")
    public Response uploadFile(@MultipartForm MultipartBody data) {
        int qnt = service.executa(data);
        return Response.ok(qnt + " registros inseridos.").build();
    }
}
