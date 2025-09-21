package com.procergs.apm.client;

import com.procergs.apm.domain.professor.ProfessorDto;
import com.procergs.quarkus.infra.util.entity.PaginatedResponse;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.rest.client.annotation.RegisterProvider;
import io.quarkus.oidc.token.propagation.common.AccessToken;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@RegisterRestClient(configKey = "professor-service")
@RegisterProvider(ErrorResponseMapper.class)
@Path("/professores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@AccessToken
public interface ProfessorClient {

    @GET
    @Path("/{id}")
    ProfessorDto consultaPorId(@PathParam("id") Long id);

    @POST
    Response inclui(ProfessorDto professor);

    @PUT
    @Path("/{id}")
    Response altera(@PathParam("id") Long id, ProfessorDto professor);

    @DELETE
    @Path("/{id}")
    Response exclui(@PathParam("id") Long id);

    @GET
    PaginatedResponse<ProfessorDto> lista(
        @QueryParam("pagina") int pagina,
        @QueryParam("tamanhoPagina") int tamanhoPagina,
        @QueryParam("asc") boolean asc,
        @QueryParam("nomeProf") String nomeProf,
        @QueryParam("disciplina") String disciplina,
        @QueryParam("email") String email);
}