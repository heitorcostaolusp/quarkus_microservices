package com.procergs.apm.client;

import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.quarkus.infra.util.entity.PaginatedResponse;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.rest.client.annotation.RegisterProvider;
import io.quarkus.oidc.token.propagation.common.AccessToken;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@RegisterRestClient(configKey = "aluno-service")
@RegisterProvider(ErrorResponseMapper.class)
@Path("/alunos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@AccessToken
public interface AlunoClient {

    @GET
    @Path("/{id}")
    AlunoDto consultaPorId(@PathParam("id") Long id);

    @POST
    Response inclui(AlunoDto aluno);

    @PUT
    @Path("/{id}")
    Response altera(@PathParam("id") Long id, AlunoDto aluno);

    @DELETE
    @Path("/{id}")
    Response exclui(@PathParam("id") Long id);

    @GET
    PaginatedResponse<AlunoDto> lista(
        @QueryParam("pagina") int pagina,
        @QueryParam("tamanhoPagina") int tamanhoPagina,
        @QueryParam("asc") boolean asc,
        @QueryParam("nomeAlu") String nomeAlu,
        @QueryParam("versao") Integer versao,
        @QueryParam("propriedade") String propriedade);
}