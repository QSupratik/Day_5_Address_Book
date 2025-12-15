import java.awt.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Address Book Program\nCreating sn Address Book\n");
        AddressBook ad = new AddressBook();

        //Creating a new contact
        ad.createContact();
        ad.createContact();
        ad.displayAllContacts();

        //Editing a contact using their name
        System.out.println("Enter the first mame of the contact to be edited\n");
        Scanner ip = new Scanner(System.in);
        String name = ip.next();
        ad.editContact(name);
        ad.displayAllContacts();

        //Deleting a contact using their name
        System.out.println("Enter the name of the contact to be deleted\n");
        name = ip.next();
        ad.deleteContact(name);
        ad.displayAllContacts();
    }
}