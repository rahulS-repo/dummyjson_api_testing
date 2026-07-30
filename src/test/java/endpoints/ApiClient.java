package endpoints;

import static io.restassured.RestAssured.given;

import base.SpecificationFactory;
import io.restassured.response.Response;

import java.util.Objects;

public class ApiClient {
    public ApiClient() {

    }
    public Response post(String path, Object body) {
        return given()
                .spec(SpecificationFactory.getReqSpec())
                .body(body)
                .when()
                .post(path)
                .then()
                .spec(SpecificationFactory.getResSpec())
                .extract()
                .response();
    }
    public Response get(String path) {
        return given()
                .spec(SpecificationFactory.getReqSpec())
                .when()
                .get(path)
                .then()
                .spec(SpecificationFactory.getResSpec())
                .extract()
                .response();
    }
    public Response put(String path, Object body) {
        return given()
                .spec(SpecificationFactory.getReqSpec())
                .body(body)
                .when()
                .put(path)
                .then()
                .spec(SpecificationFactory.getResSpec())
                .extract()
                .response();
    }
    public Response delete(String path) {
        return given()
                .spec(SpecificationFactory.getReqSpec())
                .when()
                .delete(path)
                .then()
                .spec(SpecificationFactory.getResSpec())
                .extract()
                .response();
    }

    public Response get(String path, String token) {
        return given()
                .spec(SpecificationFactory.getReqSpec())
                .header("Authorization", "Bearer " + token)
                .when()
                .get(path)
                .then()
                .spec(SpecificationFactory.getResSpec())
                .extract()
                .response();
    }
}
