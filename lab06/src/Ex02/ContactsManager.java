package Ex02;

import java.util.ArrayList;
import java.util.List;

public class ContactsManager implements ContactsInterface {
    private List<Contact> contacts;
    private ContactsStorageInterface store;

    public ContactsManager() {
        this.contacts = new ArrayList<>();
    }

    @Override
    public void openAndLoad(ContactsStorageInterface store) {
        this.store = store;
        this.contacts = store.loadContacts();
    }

    @Override
    public void saveAndClose() {
        this.store.saveContacts(this.contacts);
    }

    @Override
    public void saveAndClose(ContactsStorageInterface store) {
        store.saveContacts(this.contacts);
    }

    @Override
    public boolean exist(Contact contact) {
        for (Contact con : this.contacts) {
            if (con.getName().equals(contact.getName()) && contact.getNumber() == con.getNumber()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Contact getByName(String name) {

        for (Contact contact : contacts) {
            if (contact.getName().equals(name))
                return contact;
        }
        return null;
    }

    @Override
    public boolean add(Contact contact) {
        if (!exist(contact)) {
            Contact contactByName = getByName(contact.getName());
            if (contactByName != null) {
                contacts.remove(contactByName);
                this.contacts.add(contact);
                System.out.println("Contact updated: " + contact);
            } else {
                this.contacts.add(contact);
                System.out.println("Contact added: " + contact);
            }
            return true;
        } else {
            System.out.println("Contact already exists");
            return false;
        }
    }

    @Override
    public boolean remove(Contact contact) {
        if (exist(contact)) {
            contacts.remove(contact);
            System.out.println("Contact removed: " + contact);
            return true;
        } else {
            System.out.println("Contact doesn't exist");
            return false;
        }
    }

    public List<Contact> getContacts() {
        return contacts;
    }
}
