package com.dhruv.whatsapp_chatbot.model;

public class MessageResponse {
 private String reply;

    public MessageResponse(String reply) {
    this.reply = reply;
}

    public String getMessage() {
         return reply; }

    public void setMessage(String message) {
         this.reply = message; }
}
