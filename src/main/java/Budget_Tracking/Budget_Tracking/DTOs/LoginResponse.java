package Budget_Tracking.Budget_Tracking.DTOs;

public class LoginResponse {
    private String token;
    private String name;

    public String getToken() {
        return token;
    }

    public LoginResponse(String token, String name) {
        this.token = token;
        this.name = name;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
