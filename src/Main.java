import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContactManager manager = new ContactManager();
        while (true) {
            System.out.println("\n===== CONTACT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Phone Number: ");
                    String phone = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();
                    Contact contact =
                            new Contact(name, phone, email);
                    manager.addContact(contact);
                    break;
                case 2:
                    manager.viewContacts();
                    break;
                case 3:
                    System.out.print("Enter Name to Search: ");
                    String searchName = scanner.nextLine();
                    manager.searchContact(searchName);
                    break;
                case 4:
                    System.out.print("Enter Existing Phone Number: ");
                    String oldPhone = scanner.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter New Phone Number: ");
                    String newPhone = scanner.nextLine();
                    System.out.print("Enter New Email: ");
                    String newEmail = scanner.nextLine();
                    manager.updateContact(
                            oldPhone,
                            newName,
                            newPhone,
                            newEmail
                    );
                    break;
                case 5:
                    System.out.print("Enter Phone Number to Delete: ");
                    String deletePhone = scanner.nextLine();
                    manager.deleteContact(deletePhone);
                    break;
                case 6:
                    System.out.println("Thank You!");
                    scanner.close();
                    System.exit(0);
                    break;
                    default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}