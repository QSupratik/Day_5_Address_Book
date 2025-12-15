import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {
    ArrayList<Contact> addressBook = new ArrayList<>();
    Scanner ip = new Scanner(System.in);

    public void createContact(){
        Contact c = new Contact();
        addressBook.add(c);
    }

    public void editContact(String name){
        for(Contact c : addressBook){
            if(c.firstName.equals(name)){
                System.out.println("Enter the new phone number\n");
                String phone = ip.next();
                c.phoneNumber=phone;
                break;
            }
        }
    }

    public void displayAllContacts(){
        for(Contact c : addressBook){
            System.out.println(c.firstName + ' ' + c.lastName + '\n');
            System.out.println(c.address + ' ' + c.state + ' ' + c.city + '\n');
            System.out.println(c.phoneNumber + ' ' + c.email + ' ' + c.pin + "\n\n");
        }
    }

    public void deleteContact(String name){
        Contact c1=null;
        for(Contact c: addressBook){
            if(c.firstName.equals(name)){
                c1=c;
                break;
            }
        }
        addressBook.remove(c1);
    }
}
