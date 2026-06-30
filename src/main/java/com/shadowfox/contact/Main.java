package com.shadowfox.contact;

import com.shadowfox.contact.exception.ContactNotFoundException;
import com.shadowfox.contact.model.Contact;
import com.shadowfox.contact.service.ContactManager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ContactManager manager = new ContactManager();

        while (true) {

            System.out.println("\n===== CONTACT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    manager.addContact(
                            new Contact(name, phone, email)
                    );

                    break;

                case 2:

                    manager.displayContacts();
                    break;

                case 3:

                    System.out.print("Enter Phone Number: ");
                    phone = sc.nextLine();

                    Contact contact = manager.searchContact(phone);

                    if (contact != null)
                        System.out.println(contact);
                    else
                        System.out.println("Contact not found.");

                    break;

                case 4:

                    try {

                        System.out.print("Enter Existing Phone Number: ");
                        phone = sc.nextLine();

                        System.out.print("New Phone Number: ");
                        String newPhone = sc.nextLine();

                        System.out.print("New Email: ");
                        String newEmail = sc.nextLine();

                        manager.updateContact(phone, newPhone, newEmail);

                    } catch (ContactNotFoundException e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 5:

                    try {

                        System.out.print("Enter Phone Number: ");
                        phone = sc.nextLine();

                        manager.deleteContact(phone);

                    } catch (ContactNotFoundException e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 6:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}
