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
}