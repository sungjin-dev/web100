package com.web;

public class Apply {
    private final int id;
    private final String userName;
    private final String userEmail;
    private final String userSubject;
    
    public Apply(int id, String userName, String userEmail, String userSubject) {
        this.id = id;
        this.userName = userName;
        this.userEmail = userEmail;
        this.userSubject = userSubject;
    }

    public int getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getUserSubject() {
        return userSubject;
    }
    
}
