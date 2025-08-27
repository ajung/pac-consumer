package de.tollcollect;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class MainAppTest {
    @Test
    void testHelloEndpoint() {
        given()
                .when().get("/run")
                .then()
                .statusCode(200)
                .body(is("Hello from Quarkus REST"));
    }

}