package payloads;

public class AuthPayload extends Object{
    private String username;
    private String password;
    private Double expiresInMins;
    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
    public Double getExpiresInMins() {
        return expiresInMins;
    }
    public void setExpiresInMins(double expiresInMins) {
        this.expiresInMins = expiresInMins;
    }
}
