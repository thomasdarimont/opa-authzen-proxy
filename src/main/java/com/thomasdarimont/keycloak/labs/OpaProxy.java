package com.thomasdarimont.keycloak.labs;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/v1")
public class OpaProxy {

    @Inject
    @RestClient
    OpaClient opaClient;

    @Inject
    UriInfo uriInfo;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("{path:.*}")
    public Response proxy(Object body) {

        var fullpath = uriInfo.getAbsolutePath().getPath().substring(1);

        var input = new OpaInput(body);
        var response = opaClient.checkAccess(fullpath, input);
        var output = response.readEntity(OpaOutput.class);

        return Response.status(response.getStatus()) //
                .entity(output.result()) //
                .build();
    }

}
