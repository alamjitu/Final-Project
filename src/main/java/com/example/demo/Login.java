package com.example.demo;

public class Login {
    private Integer Id;
    private String Password;

    public Login(Integer id, String password) {
        Id = id;
        Password = password;
    }

    public Integer getId() {
        return Id;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    @Override
    public String toString() {
        return "Login{" +
                "Id=" + Id +
                ", Password='" + Password + '\'' +
                '}';
    }
}
