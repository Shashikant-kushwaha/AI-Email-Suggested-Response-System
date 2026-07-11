package org.example.model;

public class EmailPair {

    private String email;
    private String reply;

    public EmailPair() {
    }

    public EmailPair(String email, String reply) {
        this.email = email;
        this.reply = reply;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }
}