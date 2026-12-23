package com.friendlyNeighbours.data.models;

public class User {
    private int userId;
    private String fullName;
    private String email;
    private String password;

    public User(int userId, String fullName, String email, String password) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
    }

    public int getUserId(String email, String password) {
        if (this.email.equals(email) && this.password.equals(password)) return userId;

        throw new IllegalArgumentException("Invalid Email or Password");
    }

    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }
}
