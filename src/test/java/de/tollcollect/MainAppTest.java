package de.tollcollect;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito;
import java.util.Collections;
import java.util.Set;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class MainAppTest {
    @InjectMock
    @RestClient
    Consumer consumer;

    @Test
    void testHelloEndpoint() {
        Consumer.Extension ext = new Consumer.Extension();
        ext.id = "io.quarkus:quarkus-hibernate-validator";
        ext.name = "Hibernate Validator";
        ext.shortName = "hibernate-validator";
        ext.keywords = Collections.singletonList("validation");
        Mockito.when(consumer.getExtensionsById(Mockito.anyString()))
                .thenReturn(Set.of(ext));

        given()
                .when().get("/run")
                .then()
                .statusCode(200)
                .body("[0].id", is("io.quarkus:quarkus-hibernate-validator"))
                .body("[0].name", is("Hibernate Validator"))
                .body("[0].shortName", is("hibernate-validator"))
                .body("[0].keywords[0]", is("validation"));
    }

}