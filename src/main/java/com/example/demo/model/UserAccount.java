package com.example.demo.model;

import java.io.Serializable;

// model class for user accounts
public class UserAccount implements Serializable {
    private static final long serialVersionUID = 1L;

    private String userId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String role;
    private String password;

    public UserAccount() {
    }

    public UserAccount(String userId, String fullName, String email, String phoneNumber, String role, String password) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.password = password;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // these are for tableview PropertyValueFactory
    public String getName() {
        return fullName;
    }

    public String getPhone() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return userId + " - " + fullName;
    }
}
