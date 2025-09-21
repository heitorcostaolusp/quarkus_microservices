package com.procergs.apm.resource;

import com.procergs.apm.domain.escola.CriarEscolaCompletaDto;
import com.procergs.apm.domain.escola.EscolaCompletaResponseDto;
import com.procergs.apm.service.CriaEscolaSagaKafka;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/escola-kafka")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EscolaKafkaResource {

    @Inject
    CriaEscolaSagaKafka criaEscolaSagaKafka;

    @POST
    public Response criarEscolaCompleta(CriarEscolaCompletaDto request) {
        try {
            EscolaCompletaResponseDto response = criaEscolaSagaKafka.executar(request);
            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro: " + e.getMessage())
                    .build();
        }
    }
}