package com.example.demo.model;

import java.io.Serializable;

public class AcademyInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    private String academyName;
    private String phoneNumber;
    private String email;
    private String academyAddress;

    public AcademyInfo() {
    }

    public AcademyInfo(String academyName, String phoneNumber, String email, String academyAddress) {
        this.academyName = academyName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.academyAddress = academyAddress;
    }

    public String getAcademyName() {
        return academyName;
    }

    public void setAcademyName(String academyName) {
        this.academyName = academyName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAcademyAddress() {
        return academyAddress;
    }

    public void setAcademyAddress(String academyAddress) {
        this.academyAddress = academyAddress;
    }
}
