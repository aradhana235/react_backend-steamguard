package com.alphacore.model;

public class LoginResponse {

    private String status;
    private String email;
    private String customerId;

    public LoginResponse(
            String status,
            String email,
            String customerId
    ) {
        this.status = status;
        this.email = email;
        this.customerId = customerId;
    }

    public String getStatus() {
        return status;
    }

    public String getEmail() {
        return email;
    }

    public String getCustomerId() {
        return customerId;
    }
}