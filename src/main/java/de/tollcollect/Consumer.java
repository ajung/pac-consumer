package de.tollcollect;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

import java.util.List;
import java.util.Set;

/**
 * To use it via injection.
 * <p>
 * {@code
 *
 * @Inject
 * @RestClient Consumer consumer;
 * <p>
 * public void doSomething() {
 * Set<Consumer.Extension> restClientExtensions = consumer.getExtensionsById("io.quarkus:quarkus-hibernate-validator");
 * }
 * }
 */
@ApplicationScoped
@RegisterRestClient(baseUri = "https://stage.code.quarkus.io/api")
public interface Consumer {

    @GET
    @Path("/extensions")
    Set<Extension> getExtensionsById(@QueryParam("id") String id);

    class Extension {
        public String id;
        public String name;
        public String shortName;
        public List<String> keywords;
    }
}
