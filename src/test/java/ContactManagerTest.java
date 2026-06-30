package com.shadowfox.contact.test;

import com.shadowfox.contact.model.Contact;
import com.shadowfox.contact.service.ContactManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContactManagerTest {

    @Test
    void testAddContact() {

        ContactManager manager = new ContactManager();

        manager.addContact(
                new Contact(
                        "Vrushali",
                        "9876543210",
                        "vrushali@gmail.com"
                )
        );

        assertNotNull(
                manager.searchContact("9876543210")
        );
    }
}