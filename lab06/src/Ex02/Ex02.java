package Ex02;

public class Ex02 {
    public static void main(String[] args) {
        // Create a contact manager and use binary storage
        ContactsManager manager = new ContactsManager();
        ContactsBIN binaryStore = new ContactsBIN("contacts.bin");

        // Load contacts from file (if any)
        try {
            manager.openAndLoad(binaryStore);
        } catch (Exception e) {
            System.out.print("");
        }

        // Add new contacts
        manager.add(new Contact("Alice", 123456));
        manager.add(new Contact("Bob", 654321));
        manager.add(new Contact("Charlie", 111222));

        // Save to binary file
        manager.saveAndClose();

        // Re-load to verify
        ContactsManager checkManager = new ContactsManager();
        checkManager.openAndLoad(binaryStore);

        System.out.println("=== Loaded Contacts from Binary ===");
        for (Contact c : checkManager.getContacts()) {
            System.out.println(c);
        }

        ContactsManager txtManager = new ContactsManager();
        ContactsTXT textStore = new ContactsTXT("contacts.txt");

        try {
            txtManager.openAndLoad(textStore);
            System.out.println();
        } catch (Exception e) {
            System.out.println();
        }

        txtManager.add(new Contact("Diana", 444555));
        txtManager.add(new Contact("Evan", 777888));
        txtManager.saveAndClose();

        ContactsManager txtCheck = new ContactsManager();
        txtCheck.openAndLoad(textStore);
        System.out.println("\n=== Loaded Contacts from Text ===");
        for (Contact c : txtCheck.getContacts()) {
            System.out.println(c);
        }
    }
}
