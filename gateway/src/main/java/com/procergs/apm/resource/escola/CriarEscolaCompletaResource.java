package com.procergs.apm.resource.escola;

import com.procergs.apm.domain.escola.CriarEscolaCompletaDto;
import com.procergs.apm.domain.escola.EscolaCompletaResponseDto;
import com.procergs.apm.service.CriaEscolaSaga;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/escola-completa")
@Tag(name = "Escola Saga")
@RequestScoped
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CriarEscolaCompletaResource {

    @Inject
    CriaEscolaSaga criaEscolaSaga;

    @POST
    @RolesAllowed("APM:ESCOLA:NOVO")
    @Operation(summary = "Cria escola completa com Saga Pattern (Professor + Alunos + Turma)")
    public Response criarEscolaCompleta(CriarEscolaCompletaDto request) {
        try {
            EscolaCompletaResponseDto resultado = criaEscolaSaga.executar(request);
            return Response.ok(resultado).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity("Erro: " + e.getMessage())
                .build();
        }
    }
}