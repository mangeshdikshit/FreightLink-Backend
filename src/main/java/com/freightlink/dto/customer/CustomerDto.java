package com.freightlink.dto.customer;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CustomerDto {

    @NotBlank(message = "Name is Required!")
    private String name;

    @NotBlank(message = "Email is Required!")
    @Email(message = "Enter Valid Email!")
    private String email;

    @NotBlank(message = "Mobile Number is Required!")
    @Size(min = 10, max = 10, message = "Enter Valid Mobile Number!")
    private String mobile;

    @NotBlank(message = "Password is required!")
    @Size(min = 8, message = "Password length must be minimum 8!")
    private String password;

    @NotBlank(message = "Role is Required!")
    private String role;

//    @NotBlank(message = "Preferred Mode is required!")
    private String preferredMode;

    private String accountStatus;

    public CustomerDto() {
    }

    public CustomerDto(String name, String email, String mobile, String password, String role, String preferredMode, String accountStatus) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.password = password;
        this.role = role;
        this.preferredMode = preferredMode;
        this.accountStatus = accountStatus;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPreferredMode() {
        return preferredMode;
    }

    public void setPreferredMode(String preferredMode) {
        this.preferredMode = preferredMode;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }
}
