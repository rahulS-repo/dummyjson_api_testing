package tests;

import endpoints.AuthApiClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import payloads.AuthPayload;

public class AuthTest {
    private final AuthApiClient authApiClient;

    public AuthTest() {
        this.authApiClient = new AuthApiClient();
    }

    @Test
    public void verifyLoginWithValidCredentials() {
        AuthPayload loginCredentials = new AuthPayload();
        loginCredentials.setUsername("emilys");
        loginCredentials.setPassword("emilyspass");
        Response response = authApiClient.login(loginCredentials);
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.getBody().jsonPath().getString("email"),"emily.johnson@x.dummyjson.com");
    }

    @Test
    public void verifyLoginWithInvalidPassword() {
        AuthPayload loginCredentials = new AuthPayload();
        loginCredentials.setUsername("emilys");
        loginCredentials.setPassword("wrongpassword");
        Response response = authApiClient.login(loginCredentials);
        Assert.assertEquals(response.getStatusCode(), 400);
        Assert.assertEquals(response.getBody().jsonPath().getString("message"), "Invalid credentials");
    }
    @Test
    public void verifyLoginWithNonExistentUser() {
        AuthPayload loginCredentials = new AuthPayload();
        loginCredentials.setUsername("nonexistentuser");
        loginCredentials.setPassword("somepassword");
        Response response = authApiClient.login(loginCredentials);
        Assert.assertEquals(response.getStatusCode(), 400);
        Assert.assertEquals(response.getBody().jsonPath().getString("message"), "Invalid credentials");
    }
    @Test
    public void verifyLoginWithExpiredToken() {
        AuthPayload loginCredentials = new AuthPayload();
        loginCredentials.setUsername("emilys");
        loginCredentials.setPassword("emilyspass");
        loginCredentials.setExpiresInMins(0.1);

        Response response = authApiClient.login(loginCredentials);
        String token = response.getBody().jsonPath().getString("accessToken");
        Response validateResponse = authApiClient.validateToken(token);
        Assert.assertEquals(validateResponse.getStatusCode(), 401);
        Assert.assertEquals(validateResponse.getBody().jsonPath().getString("message"), "Invalid/Expired Token!");
    }
}
