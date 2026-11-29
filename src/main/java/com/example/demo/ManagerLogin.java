package com.example.demo;

public class ManagerLogin {
    private Integer ID;
    private  String PASSWORD;

    public ManagerLogin(Integer ID, String PASSWORD) {
        this.ID = ID;
        this.PASSWORD = PASSWORD;
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public String getPASSWORD() {
        return PASSWORD;
    }

    public void setPASSWORD(String PASSWORD) {
        this.PASSWORD = PASSWORD;
    }

    @Override
    public String toString() {
        return "ManagerLogin{" +
                "ID=" + ID +
                ", PASSWORD='" + PASSWORD + '\'' +
                '}';
    }
}
