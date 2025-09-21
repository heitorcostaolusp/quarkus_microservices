package com.procergs.apm.client;

import org.eclipse.microprofile.rest.client.ext.ResponseExceptionMapper;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ErrorResponseMapper implements ResponseExceptionMapper<RuntimeException> {

    @Override
    public RuntimeException toThrowable(Response response) {
        if (response.getStatus() >= 400) {
            try {
                String errorMessage = response.readEntity(String.class);
                return new RuntimeException(errorMessage != null && !errorMessage.trim().isEmpty() 
                    ? errorMessage.trim() 
                    : "HTTP " + response.getStatus() + " " + response.getStatusInfo().getReasonPhrase());
            } catch (Exception e) {
                return new RuntimeException("HTTP " + response.getStatus() + " " + response.getStatusInfo().getReasonPhrase());
            }
        }
        return null;
    }
}