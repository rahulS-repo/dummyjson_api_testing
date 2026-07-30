package endpoints;

import io.restassured.response.Response;
import payloads.AuthPayload;

import java.util.Objects;

public class AuthApiClient extends ApiClient{
    private final String PATH = "/auth";

    public AuthApiClient() {}

    public Response login(AuthPayload loginCredentials) {
        return post(PATH+"/login", loginCredentials);
    }
    public Response validateToken(String token) {
        return get(PATH + "/me", token);
    }

}
