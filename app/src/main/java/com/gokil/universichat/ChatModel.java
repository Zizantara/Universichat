package com.gokil.universichat;

public class ChatModel {
    private String username;
    private String lastMessage;
    // Kita simulasi gambar pakai int resource ID dulu
    private int profileImage;

    public ChatModel(String username, String lastMessage, int profileImage) {
        this.username = username;
        this.lastMessage = lastMessage;
        this.profileImage = profileImage;
    }

    public String getUsername() { return username; }
    public String getLastMessage() { return lastMessage; }
    public int getProfileImage() { return profileImage; }
}