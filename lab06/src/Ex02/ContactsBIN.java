package Ex02;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContactsBIN implements ContactsStorageInterface {
    private List<Contact> contacts;
    private final String fileName;

    public ContactsBIN(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public List<Contact> loadContacts() {
        this.contacts = new ArrayList<>();
        try (DataInputStream dis = new DataInputStream(new FileInputStream(this.fileName))) {
            while (dis.available() > 0) {
                String line = dis.readUTF(); // Matches writeUTF
                String[] lineParts = line.split(":");
                Contact contact = new Contact(lineParts[0], Integer.parseInt(lineParts[1]));
                contacts.add(contact);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error Loading File:"+e);
        }

        return contacts;
    }

    @Override
    public boolean saveContacts(List<Contact> list) {
        String fileName = "contacts.bin";
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(fileName))) {
            for (Contact contact : list) {
                String line = contact.getName() + ":" + contact.getNumber();
                dos.writeUTF(line);
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error Saving to file" + e);
            return false;
        }

    }

}
