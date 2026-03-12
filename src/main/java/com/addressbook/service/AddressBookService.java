package com.addressbook.service;

import com.addressbook.model.Contact;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressBookService {

    private List<Contact> contactList = new ArrayList<>();

    public List<Contact> getContacts() {
        return contactList;
    }

    public Contact addContact(Contact contact) {
        contactList.add(contact);
        return contact;
    }
}