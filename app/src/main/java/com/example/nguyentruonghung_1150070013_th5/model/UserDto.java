package com.example.nguyentruonghung_1150070013_th5.model;

public class UserDto {
    private String email;
    private String password;
    private String fullName;

    public UserDto(String email, String password, String fullName) {
        this.email = email;
        this.password = password;
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }
}
