package org.example.test_5_11_2026;

public class CustomerReminder {
    private String text;
    private String date;

    public CustomerReminder(String text,  String date) {
        this.text = text;
        this.date = date;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}