package ru.top.academy.entity;

public class User implements UserImpl {

    private boolean isOnline;

    public boolean isOnline() {
        return isOnline;
    }

    public void setOnline(boolean online) {
        this.isOnline = online;
    }


}
