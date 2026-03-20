package com.freightlink.dto.customer;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CustomerLoginDto {

    @NotBlank(message = "Email is Required!")
    @Email(message = "Email must be Valid!")
    private String email;

    @NotBlank(message = "Password is Required!")
    @Size(min = 8, message = "Password length must be greater than 8")
    private String password;

    public CustomerLoginDto() {
    }

    public CustomerLoginDto(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
