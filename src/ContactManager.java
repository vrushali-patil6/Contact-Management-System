import java.util.ArrayList;
import java.util.regex.Pattern;
public class ContactManager {
    private ArrayList<Contact> contacts = new ArrayList<>();
    public boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }
    public boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.matches(regex, email);
    }
    public boolean phoneExists(String phone) {
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(phone)) {
                return true;
            }
        }
        return false;
    }
    public void addContact(Contact contact) {
        if (!isValidPhone(contact.getPhoneNumber())) {
            System.out.println("Invalid phone number! Enter 10 digits.");
            return;
        }
        if (!isValidEmail(contact.getEmail())) {
            System.out.println("Invalid email format!");
            return;
        }
        if (phoneExists(contact.getPhoneNumber())) {
            System.out.println("Phone number already exists!");
            return;
        }
        contacts.add(contact);
        System.out.println("Contact added successfully!");
    }
    public void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        for (Contact contact : contacts) {
            System.out.println("-----------------------");
            System.out.println("Name : " + contact.getName());
            System.out.println("Phone: " + contact.getPhoneNumber());
            System.out.println("Email: " + contact.getEmail());
        }
    }
    public void searchContact(String name) {
        boolean found = false;
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {

                System.out.println("Contact Found!");
                System.out.println("Name : " + contact.getName());
                System.out.println("Phone: " + contact.getPhoneNumber());
                System.out.println("Email: " + contact.getEmail());

                found = true;
            }
        }
        if (!found) {
            System.out.println("Contact not found.");
        }
    }
    public void updateContact(String phoneNumber,
                              String newName,
                              String newPhone,
                              String newEmail) {
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(phoneNumber)) {
                if (!isValidPhone(newPhone)) {
                    System.out.println("Invalid phone number!");
                    return;
                }
                if (!isValidEmail(newEmail)) {
                    System.out.println("Invalid email!");
                    return;
                }
                contact.setName(newName);
                contact.setPhoneNumber(newPhone);
                contact.setEmail(newEmail);
                System.out.println("Contact updated successfully!");
                return;
            }
        }
        System.out.println("Contact not found.");
    }
    public void deleteContact(String phoneNumber) {
        Contact contactToDelete = null;
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(phoneNumber)) {
                contactToDelete = contact;
                break;
            }
        }
        if (contactToDelete != null) {
            contacts.remove(contactToDelete);
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Contact not found.");
        }
    }
}