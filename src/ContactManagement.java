import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Scanner;

class Contacts{
    String name;
    int phone;
    Contacts(String name,int phone){
        this.name=name;
        this.phone=phone;
    }
    public void display(){
        System.out.println("Name: "+name+" Phone: "+phone);
    }
}
class ContactList{

}
public class ContactManagement {
    static Scanner sc = new Scanner(System.in);
    static LinkedList<Contacts> list = new LinkedList<>();

    public static void add() {
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Phone: ");
        int phone = sc.nextInt();
        list.add(new Contacts(name, phone));
        System.out.println("Contact added successfully!");
    }

    public static void delete() {
        System.out.print("Enter Name to delete: ");
        String name = sc.next();
        list.remove(name);
        System.out.println("Contact deleted successfully!");
    }

    public static void search() {
        System.out.print("Enter Name to search: ");
        String name = sc.next();
        boolean found = false;
        for (Contacts li : list) {
            if (li.name.equals(name)) {
                found = true;
                System.out.println("Name: " + li.name + "," + " Phone: " + li.phone);
            }

        }
        if (!found) {
            System.out.println("Contact not found");
        }
    }

    public static void dis() {
        System.out.println("All Contacts: ");
        for (Contacts li : list) {
            li.display();
        }
    }

    public static void sort() {
        Collections.sort(list, new Comparator<Contacts>() {
            @Override
            public int compare(Contacts c1, Contacts c2) {
                return c1.name.compareToIgnoreCase(c2.name);
            }
        });
        System.out.println("Contacts sorted by name.");
    }

    public static void main(String[] args) {
        boolean isrunning = true;
        System.out.println("--- Contacts Manager ---\n" +
                "1. Add Contact\n" +
                "2. Delete Contact\n" +
                "3. Search Contact\n" +
                "4. Display All Contacts\n" +
                "5. Sort Contacts by Name\n" +
                "6. Exit");
        while (isrunning) {

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    add();
                    break;
                case 2:
                    delete();
                    break;
                case 3:
                    search();
                    break;
                case 4:
                    dis();
                    break;
                case 5:
                    sort();
                    break;
                case 6:
                    isrunning=false;
                    System.out.println("Exiting Contacts Manager...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
                    break;
            }
        }
    }
}