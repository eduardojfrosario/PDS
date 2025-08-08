package Ex02;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ContactsTXT implements ContactsStorageInterface {
    private List<Contact> contacts;
    private final String fileName;

    public ContactsTXT(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public List<Contact> loadContacts() {
        this.contacts = new ArrayList<>();
        File file = new File(this.fileName);
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNext()) {
                String[] line = reader.nextLine().split(":");
                Contact contact = new Contact(line[0], Integer.parseInt(line[1]));
                this.contacts.add(contact);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error Loading File:" + e);
        }

        return this.contacts;
    }


    @Override
    public boolean saveContacts(List<Contact> list) {
        String fileName = "contacts.txt";
        File file = new File(fileName);
        try (FileWriter writer = new FileWriter(file)) {
            for (Contact contact : list) {
                String line = contact.getName() + ":" + contact.getNumber() + "\n";
                writer.write(line);
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error Saving to file" + e);
            return false;
        }
    }

}
