package com.thomasdarimont.keycloak.labs;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Encoded;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 * Provides a typed REST client for OPA policy API usable as Resteasy Client Proxy.
 */
@ApplicationScoped
@RegisterRestClient(configKey = "opa-client")
public interface OpaClient {

    @Path("{path}")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    Response checkAccess(@PathParam("path") @Encoded String path, OpaInput input);
}
