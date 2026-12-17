package org.example.model;

public class User {
    private final String username;
    private final String email;
    private final String password;
    private final String password_hash;

    public User(String username, String email, String password, String password_hash) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.password_hash = password_hash;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPassword_hash() {
        return password_hash;
    }
}