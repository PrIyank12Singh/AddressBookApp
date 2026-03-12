package com.addressbook;

import com.addressbook.model.ContactPerson;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AddressBookApplication {

    static List<ContactPerson> contacts = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        while (true) {

            System.out.println("\n1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display Contacts");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addContact();
                    break;

                case 2:
                    editContact();
                    break;

                case 3:
                    deleteContact();
                    break;

                case 4:
                    displayContacts();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public static void addContact() {

        System.out.print("First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Address: ");
        String address = scanner.nextLine();

        System.out.print("City: ");
        String city = scanner.nextLine();

        System.out.print("State: ");
        String state = scanner.nextLine();

        System.out.print("Zip: ");
        String zip = scanner.nextLine();

        System.out.print("Phone Number: ");
        String phone = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        ContactPerson person = new ContactPerson(firstName, lastName, address, city, state, zip, phone, email);
        contacts.add(person);

        System.out.println("Contact Added Successfully");
    }

    public static void editContact() {

        System.out.print("Enter first name of contact to edit: ");
        String name = scanner.nextLine();

        for (ContactPerson person : contacts) {

            if (person.getFirstName().equalsIgnoreCase(name)) {

                System.out.println("Enter new details");

                System.out.print("Address: ");
                person.setAddress(scanner.nextLine());

                System.out.print("City: ");
                person.setCity(scanner.nextLine());

                System.out.print("State: ");
                person.setState(scanner.nextLine());

                System.out.print("Zip: ");
                person.setZip(scanner.nextLine());

                System.out.print("Phone Number: ");
                person.setPhoneNumber(scanner.nextLine());

                System.out.print("Email: ");
                person.setEmail(scanner.nextLine());

                System.out.println("Contact Updated Successfully");
                return;
            }
        }

        System.out.println("Contact Not Found");
    }

    public static void deleteContact() {

        System.out.print("Enter first name of contact to delete: ");
        String name = scanner.nextLine();

        for (ContactPerson person : contacts) {

            if (person.getFirstName().equalsIgnoreCase(name)) {

                contacts.remove(person);
                System.out.println("Contact Deleted Successfully");
                return;
            }
        }

        System.out.println("Contact Not Found");
    }

    public static void displayContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts available");
            return;
        }

        for (ContactPerson person : contacts) {
            person.displayContact();
        }
    }
}