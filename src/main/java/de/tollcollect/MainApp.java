package de.tollcollect;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;


@Path("/run")
public class MainApp {

    @Inject
    @RestClient
    Consumer consumer;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Consumer.Demo get() {
        return consumer.sendRequestToQuarkusProvider();
    }
}
