package com.example.demo.util;

import com.example.demo.model.UserAccount;

public class SessionManager {
    public static UserAccount currentUser;

    public static void setUser(UserAccount u){
        currentUser = u;
    }

    public static UserAccount getUser(){
        return currentUser;
    }

    public static void logout(){
        currentUser = null;
    }

    public static boolean isAdmin(){
        if(currentUser == null) return false;
        return currentUser.getRole().equals("Academic Administrator");
    }
}
