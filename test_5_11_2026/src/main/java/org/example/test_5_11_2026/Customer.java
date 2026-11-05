package org.example.test_5_11_2026;

import java.util.ArrayList;

public class Customer {

    private int id;
    private String name;
    private String email;
    private ArrayList<CustomerNote> notes;
    private ArrayList<CustomerReminder> reminders;

    public Customer(int id, String name, String email, ArrayList<CustomerNote> notes, ArrayList<CustomerReminder> reminders) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.notes = new ArrayList<>();
        this.reminders = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ArrayList<CustomerNote> getNotes() {
        return notes;
    }

    public ArrayList<CustomerReminder> getReminders() {
        return reminders;
    }
}
