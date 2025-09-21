package com.procergs.apm.client;

import com.procergs.apm.domain.turma.TurmaDto;
import com.procergs.quarkus.infra.util.entity.PaginatedResponse;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.rest.client.annotation.RegisterProvider;
import io.quarkus.oidc.token.propagation.common.AccessToken;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@RegisterRestClient(configKey = "turma-service")
@RegisterProvider(ErrorResponseMapper.class)
@Path("/turmas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@AccessToken
public interface TurmaClient {

    @GET
    @Path("/{id}")
    TurmaDto consultaPorId(@PathParam("id") Long id);

    @POST
    Response inclui(TurmaDto turma);

    @PUT
    @Path("/{id}")
    Response altera(@PathParam("id") Long id, TurmaDto turma);

    @DELETE
    @Path("/{id}")
    Response exclui(@PathParam("id") Long id);

    @GET
    PaginatedResponse<TurmaDto> lista(
        @QueryParam("pagina") int pagina,
        @QueryParam("tamanhoPagina") int tamanhoPagina,
        @QueryParam("asc") boolean asc,
        @QueryParam("nomeTurma") String nomeTurma,
        @QueryParam("periodo") String periodo,
        @QueryParam("ano") Integer ano);
}