package com.addressbook.controller;

import com.addressbook.model.Contact;
import com.addressbook.service.AddressBookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private final AddressBookService addressBookService;

    public AddressBookController(AddressBookService addressBookService) {
        this.addressBookService = addressBookService;
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Address Book Program";
    }

    @GetMapping("/contacts")
    public List<Contact> getContacts() {
        return addressBookService.getContacts();
    }

    @PostMapping("/contact")
    public Contact addContact(@RequestBody Contact contact) {
        return addressBookService.addContact(contact);
    }
}