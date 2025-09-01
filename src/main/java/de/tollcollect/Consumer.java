package de.tollcollect;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
@ApplicationScoped
@RegisterRestClient(baseUri = "http://loclahost:8082")
public interface Consumer {

    @GET
    @Path("/hello")
    Demo sendRequestToQuarkusProvider();

    class Demo {
        public String message;
        public String status;
    }
}
