package com.example.ialr.Dto;//package com.example.ialr.dto;

public class LoginResponse {
    public String token;
    public String tokenType = "Bearer";

    public LoginResponse(String token) {
        this.token = token;
    }
}
