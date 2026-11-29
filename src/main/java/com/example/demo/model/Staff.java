package com.example.demo.model;

import java.io.Serializable;

public class Staff implements Serializable {
    private static final long serialVersionUID = 1L;

    private String staffId;
    private String staffName;
    private String designation;
    private String phoneNumber;
    private String email;

    public Staff() {
    }

    public Staff(String staffId, String staffName, String designation, String phoneNumber, String email) {
        this.staffId = staffId;
        this.staffName = staffName;
        this.designation = designation;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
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

    public String getName() {
        return staffName;
    }

    public String getPhone() {
        return phoneNumber;
    }
}
