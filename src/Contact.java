import java.util.Scanner;

public class Contact {
    String firstName, lastName, address, city, state;
    String phoneNumber, email;
    int pin;

    public Contact(){
        Scanner ip = new Scanner(System.in);
        System.out.println("Enter first name\n");
        this.firstName = ip.next();

        System.out.println("Enter last name\n");
        this.lastName = ip.next();

        System.out.println("Enter address\n");
        this.address = ip.next();

        System.out.println("Enter city\n");
        this.city = ip.next();

        System.out.println("Enter state\n");
        this.state = ip.next();

        System.out.println("Enter phone number\n");
        this.phoneNumber = ip.next();

        System.out.println("Enter email\n");
        this.email = ip.next();

        System.out.println("Enter pin\n");
        this.pin = ip.nextInt();
    }
}
