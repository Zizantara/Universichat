package com.gokil.universichat;

public class PostModel {
    private String username;
    private String content;

    public PostModel(String username, String content) {
        this.username = username;
        this.content = content;
    }

    public String getUsername() { return username; }
    public String getContent() { return content; }
}