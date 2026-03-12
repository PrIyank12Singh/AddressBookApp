package com.addressbook;

import com.addressbook.model.Contact;
import com.addressbook.service.AddressBookService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class AddressBookApplication {

    public static void main(String[] args) {

        SpringApplication.run(AddressBookApplication.class, args);

        System.out.println("Welcome to Address Book Program");

        AddressBookService service = new AddressBookService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. View Contacts");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    Contact contact = new Contact();

                    System.out.print("First Name: ");
                    contact.setFirstName(sc.nextLine());

                    System.out.print("Last Name: ");
                    contact.setLastName(sc.nextLine());

                    System.out.print("Address: ");
                    contact.setAddress(sc.nextLine());

                    System.out.print("City: ");
                    contact.setCity(sc.nextLine());

                    System.out.print("State: ");
                    contact.setState(sc.nextLine());

                    System.out.print("Zip: ");
                    contact.setZip(sc.nextLine());

                    System.out.print("Phone Number: ");
                    contact.setPhoneNumber(sc.nextLine());

                    System.out.print("Email: ");
                    contact.setEmail(sc.nextLine());

                    service.addContact(contact);

                    System.out.println("Contact Added Successfully");
                    break;

                case 2:

                    System.out.print("Enter First Name to Edit: ");
                    String searchName = sc.nextLine();

                    Contact updated = new Contact();

                    System.out.print("New First Name: ");
                    updated.setFirstName(sc.nextLine());

                    System.out.print("New Last Name: ");
                    updated.setLastName(sc.nextLine());

                    System.out.print("New Address: ");
                    updated.setAddress(sc.nextLine());

                    System.out.print("New City: ");
                    updated.setCity(sc.nextLine());

                    System.out.print("New State: ");
                    updated.setState(sc.nextLine());

                    System.out.print("New Zip: ");
                    updated.setZip(sc.nextLine());

                    System.out.print("New Phone Number: ");
                    updated.setPhoneNumber(sc.nextLine());

                    System.out.print("New Email: ");
                    updated.setEmail(sc.nextLine());

                    boolean result = service.editContact(searchName, updated);

                    if (result) {
                        System.out.println("Contact Updated Successfully");
                    } else {
                        System.out.println("Contact Not Found");
                    }

                    break;

                case 3:

                    service.getContacts().forEach(c ->
                            System.out.println(
                                    c.getFirstName() + " " +
                                    c.getLastName() + " | " +
                                    c.getCity() + " | " +
                                    c.getPhoneNumber()
                            ));

                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
