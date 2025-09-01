package de.tollcollect;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class MainAppTest {
    @InjectMock
    @RestClient
    Consumer consumer;

    @Test
    void testEndpoint() {
        var demo = new Consumer.Demo();
        demo.message = "Hello from Quarkus REST";
        demo.status = "success";
        Mockito.when(consumer.sendRequestToQuarkusProvider())
                .thenReturn(demo);

        given()
                .when().get("/run")
                .then()
                .statusCode(200)
                .body("message", is("Hello from Quarkus REST"))
                .body("status", is("success"));
    }

}