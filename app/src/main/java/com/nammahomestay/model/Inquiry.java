package com.nammahomestay.model;

public class Inquiry {
    private String travelerName;
    private String message;
    private String phone;
    private String timestamp;

    public Inquiry() {} // Required for Firestore

    public Inquiry(String travelerName, String message, String phone, String timestamp) {
        this.travelerName = travelerName;
        this.message = message;
        this.phone = phone;
        this.timestamp = timestamp;
    }

    public String getTravelerName() { return travelerName; }
    public void setTravelerName(String travelerName) { this.travelerName = travelerName; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
