package com.mycompany.mavenproject;
import java.io.Serializable;
public abstract class User implements Serializable {

    private final int id;          //  عشان الـ id يفضل ثابت ومينفعش يتغير
    private String name;
    private String username;
    private String password;
    private boolean loggedIn;

    public User(int id, String name, String username, String password) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
        this.loggedIn = false;
    }

    public boolean login(String username, String password) {
        boolean ok = this.username.equals(username) && this.password.equals(password);
        if (ok) {
            loggedIn = true;
        }
        return ok;
    }

    public void logout()
    {
        loggedIn = false;
    }

    public void updateProfile(String newName, String newUsername, String newPassword) {
        if (!newName.isEmpty())
        {
            this.name = newName;
        }
        if (!newUsername.isEmpty()) {
            this.username = newUsername;
        }
        if (!newPassword.isEmpty()) {
            this.password = newPassword;
        }
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getUsername()
    {
        return username;
    }

    public boolean isLoggedIn()
    {
        return loggedIn;
    }
    public abstract String getRoleName();
}