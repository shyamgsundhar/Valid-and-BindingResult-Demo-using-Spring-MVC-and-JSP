package com.kovanlabs.validandbindingresult.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class UserModel {

    @Min(value = 1, message = "Id must be greater than 0")
    private int id;

    @NotBlank(message = "Name should not be blank")
    private String name;

    @Email(message = "Valid Email only")
    @NotBlank(message = "Email should not be blank")
    private String email;

    public UserModel() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
}