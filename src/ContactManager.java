import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ContactManager {

    private final ArrayList<Contact> contacts = new ArrayList<>();
    // LOAD CONTACTS FROM FILE
    public void readContacts() {
        contacts.clear();
        File file = new File("Contacts.txt");
        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            br.readLine(); // skip header: "name : phone"
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String name = parts[0].trim();
                    String phone = parts[1].trim();
                    contacts.add(new Contact(name, phone));
                }
            }

        } catch (Exception e) {
            System.out.println("Error reading contacts: " + e.getMessage());
        }
    }
    // ADD CONTACT
    public void AddContact(Scanner input) {
        try {
            System.out.print("Enter the Name: ");
            String name = input.nextLine();

            String phone;

            while (true) {
                System.out.print("Enter the phone (must start with 254 and be 12 digits): ");
                phone = input.nextLine();

                if (phone.startsWith("254") && phone.length() == 12 && phone.matches("\\d+")) {
                    break;
                }

                System.out.println("Invalid phone number! Try again.");
            }


            Contact contact = new Contact(name, phone);
            contacts.add(contact);

            System.out.println("Contact was added successfully.");
            writeContacts();

        } catch (Exception e) {
            System.out.println("Something went wrong.");
        }
    }
    // SAVE CONTACTS TO FILE
    public void writeContacts() {
        try (BufferedWriter write = new BufferedWriter(new FileWriter("Contacts.txt"))) {

            write.write("name,phone");
            write.newLine();

            write.newLine();
            for (Contact c : contacts) {
                write.write(c.getName() + "," + c.getPhone());
                write.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }

    // VIEW CONTACTS
    public void viewContacts() {
        File file = new File("Contacts.txt");

        if (!file.exists()) {
            System.out.println("No contacts saved yet.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("File was not found");
        }
    }

    // DELETE CONTACT
    public void deleteContact(Scanner input) {
        try {
            System.out.print("Enter the name: ");
            String name = input.nextLine();
            boolean found = false;
            for (int i = 0; i < contacts.size(); i++) {
                Contact c = contacts.get(i);

                if (c.getName().equalsIgnoreCase(name)) {
                    found = true;

                    System.out.println("Name found: " + c.getName() + " - " + c.getPhone());
                    System.out.println("1. Yes  (delete)");
                    System.out.println("2. No   (cancel)");

                    System.out.print("Enter choice: ");
                    int choice = input.nextInt();
                    input.nextLine();

                    if (choice == 1) {
                        contacts.remove(i);
                        writeContacts();
                        System.out.println("Contact deleted successfully.");
                    } else {
                        System.out.println("Deletion cancelled.");
                    }
                    return;
                }
            }
            if (!found) {
                System.out.println("Name was not found.");
            }
        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }
}
