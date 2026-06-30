package com.shadowfox.contact.service;

import com.shadowfox.contact.exception.ContactNotFoundException;
import com.shadowfox.contact.model.Contact;

import java.util.ArrayList;

public class ContactManager {

    private ArrayList<Contact> contacts;

    public ContactManager() {
        contacts = new ArrayList<>();
    }

    // Add Contact
    public void addContact(Contact contact) {

        if (searchContact(contact.getPhoneNumber()) != null) {
            System.out.println("Contact already exists!");
            return;
        }

        contacts.add(contact);
        System.out.println("Contact added successfully.");
    }

    // Search Contact
    public Contact searchContact(String phoneNumber) {

        for (Contact contact : contacts) {

            if (contact.getPhoneNumber().equals(phoneNumber)) {
                return contact;
            }
        }

        return null;
    }

    // Display All Contacts
    public void displayContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        System.out.println("\n----- CONTACT LIST -----");

        for (Contact contact : contacts) {
            System.out.println(contact);
            System.out.println("------------------------");
        }
    }

    // Update Contact
    public void updateContact(String phoneNumber,
                              String newPhone,
                              String newEmail)
            throws ContactNotFoundException {

        Contact contact = searchContact(phoneNumber);

        if (contact == null) {
            throw new ContactNotFoundException("Contact not found.");
        }

        contact.setPhoneNumber(newPhone);
        contact.setEmail(newEmail);

        System.out.println("Contact updated successfully.");
    }

    // Delete Contact
    public void deleteContact(String phoneNumber)
            throws ContactNotFoundException {

        Contact contact = searchContact(phoneNumber);

        if (contact == null) {
            throw new ContactNotFoundException("Contact not found.");
        }

        contacts.remove(contact);

        System.out.println("Contact deleted successfully.");
    }
}