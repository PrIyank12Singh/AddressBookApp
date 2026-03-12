package com.addressbook.controller;

import com.addressbook.model.Contact;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private List<Contact> contacts = new ArrayList<>();

    @GetMapping("/contact")
    public List<Contact> getContacts() {
        return contacts;
    }

    @PostMapping("/contact")
    public String addContact(@RequestBody Contact contact) {
        contacts.add(contact);
        return "Contact Added Successfully";
    }

    @PutMapping("/contact/{firstName}")
    public String updateContact(@PathVariable String firstName, @RequestBody Contact updatedContact) {

        for (Contact c : contacts) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                c.setLastName(updatedContact.getLastName());
                c.setCity(updatedContact.getCity());
                return "Contact Updated Successfully";
            }
        }

        return "Contact Not Found";
    }
}