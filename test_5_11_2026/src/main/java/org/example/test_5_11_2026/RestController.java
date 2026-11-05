package org.example.test_5_11_2026;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@org.springframework.web.bind.annotation.RestController
@RequestMapping("/api")
public class RestController {

    private final ArrayList<Customer> leads = new ArrayList<>();

    //ZADANI 1//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @PostMapping("/leads")
    public Customer addCustomer(@RequestBody Customer customer) {
        if (customer.getName() == null || customer.getEmail() == null) {
            return null;
        }
        for (Customer alreadyAcustomer : leads) {
            if (alreadyAcustomer.getEmail() != null && alreadyAcustomer.getEmail().equalsIgnoreCase(customer.getEmail())) {
                return alreadyAcustomer;
            }
        }

        Customer newCustomer = new Customer(leads.size() + 1, customer.getName(), customer.getEmail(), new ArrayList<>(), new ArrayList<>()
        );

        leads.add(newCustomer);
        return newCustomer;
    }

    @GetMapping("/leads")
    public ArrayList<Customer> getLeads() {
        return leads;
    }

    //ZADANI 2//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @PostMapping("/leads/{id}/notes")
    public CustomerNote addNote(@PathVariable int id, @RequestBody CustomerNote note) {
        if (note.getText() == null || note.getText().isEmpty()) {
            return null;
        }

        Customer customer = leads.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);

        if (customer == null) {
            return null;
        }

        CustomerNote newNote = new CustomerNote(note.getText());
        customer.getNotes().add(newNote);
        return newNote;
    }

    @GetMapping("/leads/{id}/notes")
    public ArrayList<CustomerNote> getNotes(@PathVariable int id) {

        Customer customer = leads.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);

        if (customer == null) {
            return null;
        }

        return customer.getNotes();
    }

    //ZADANI 3//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @PostMapping("/leads/{id}/reminders")
    public CustomerReminder addReminder(@PathVariable int id, @RequestBody CustomerReminder reminder) {
        if (reminder.getText() == null || reminder.getText().isEmpty() || reminder.getDate() == null || reminder.getDate().isEmpty()) {
            return null;
        }

        Customer customer = leads.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);

        if (customer == null) {
            return null;
        }

        CustomerReminder newReminder = new CustomerReminder(reminder.getText(), reminder.getDate());
        customer.getReminders().add(newReminder);
        return newReminder;
    }

    @GetMapping("/leads/{id}/reminders")
    public ArrayList<CustomerReminder> getReminders(@PathVariable int id) {

        Customer customer = leads.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);

        if (customer == null) {
            return null;
        }

        return customer.getReminders();
    }
}