package com.gokil.universichat;

public class PollModel {
    private String question;
    private boolean isVoted = false; // Status apakah user sudah memilih

    public PollModel(String question) {
        this.question = question;
    }

    public String getQuestion() { return question; }

    public boolean isVoted() { return isVoted; }
    public void setVoted(boolean voted) { isVoted = voted; }
}