package com.manthan.scheduler.Models;

public class Session {

    private boolean remember;
    private String username;

    public Session() {}

    public Session(boolean remember, String username) {
        this.remember = remember;
        this.username = username;
    }

    public boolean isRemember() {
        return remember;
    }

    public void setRemember(boolean remember) {
        this.remember = remember;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}