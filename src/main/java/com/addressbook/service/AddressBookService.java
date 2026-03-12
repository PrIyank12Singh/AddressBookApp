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

    public boolean editContact(String firstName, Contact updatedContact) {

        for (int i = 0; i < contactList.size(); i++) {

            Contact existing = contactList.get(i);

            if (existing.getFirstName().equalsIgnoreCase(firstName)) {
                contactList.set(i, updatedContact);
                return true;
            }
        }

        return false;
    }
}