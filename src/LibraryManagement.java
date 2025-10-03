import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Books{
    int book_id;
    String book_name;
    Books(int book_id,String book_name){
        this.book_id=book_id;
        this.book_name=book_name;
    }
    public void display(){
        System.out.println("ID: "+book_id+" | Title: "+book_name);
    }
}
class Library{
    List<Books>booksl=new ArrayList<>();
    public void add(Scanner sc){
        System.out.print("Enter Book ID : ");
        int b_id=sc.nextInt();
        sc.nextLine();
        for (Books b : booksl) {
            if (b.book_id == b_id) {
                System.out.println("⚠️ Book ID already exists! Try again with a different ID.");
                return;
            }
        }
        System.out.print("Enter Book Name : ");
        String b_name=sc.nextLine();
        booksl.add(new Books(b_id,b_name));

        System.out.println("✅ Book added successfully!");
    }
    public void display(){
        if(booksl.isEmpty()){
            System.out.println("⚠️ No Books found!");
        }
        else{
            System.out.println(" ___ Book List ___ ");
            for(Books b:booksl){
                b.display();
            }
        }
    }

    public void search(Scanner sc) {
        System.out.print("Enter Book ID to search: ");
        int id=sc.nextInt();
        boolean found=false;
        for(Books b:booksl){
            if(b.book_id==id) {
                found = true;
                System.out.println("🔍 Found -> Title: "+b.book_name);
                break;
            }
        }
        if(!found){
            System.out.println("❌ Book not found!");
        }

    }
}
public class LibraryManagement {
    public static void main(String[] args){
        Library lb=new Library();
        Scanner sc=new Scanner(System.in);
        System.out.println("=============================\n" +
                "     📚 Library System\n" +
                "=============================\n" +
                "1. Add Book\n" +
                "2. Display Books\n" +
                "3. Search Book\n" +
                "4. Exit\n" +
                "-----------------------------");
        boolean isrunning=true;
        while(isrunning){
            System.out.print("Enter choice : ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    lb.add(sc);
                    break;
                case 2:
                    lb.display();
                    break;
                case 3:
                    lb.search(sc);
                    break;
                case 4:
                    isrunning=false;
                    System.out.println("👋 Exiting Library System... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!!");
                    break;
            }


        }
        sc.close();
    }
}
