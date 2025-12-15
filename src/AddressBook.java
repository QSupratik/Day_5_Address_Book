import java.util.ArrayList;

public class AddressBook {
    ArrayList<Contact> addressBook = new ArrayList<>();

    public void createContact(){
        Contact c = new Contact();
        addressBook.add(c);
    }

    public void editContact(){

    }
}
