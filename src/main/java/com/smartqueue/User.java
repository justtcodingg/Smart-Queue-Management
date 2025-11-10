package com.smartqueue;

public abstract class User {
    protected String userId;
    protected String username;
    protected String email;
    protected Admin admin;

    public User(String userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.admin = Admin.getInstance();
    }

    public abstract boolean login(String userId);

    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
}
