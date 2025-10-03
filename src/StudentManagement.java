import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Students{
    int id;
    String name;
    double cgpa;
    Students(int id,String name,double cgpa){
        this.id=id;
        this.name=name;
        this.cgpa=cgpa;
    }
    public void display(){

        System.out.println("ID: "+id+" | "+"Name: "+name+" | "+"Cgpa: "+cgpa);
    }
}
class Record{

    List<Students> list=new ArrayList<>();
    public void add(Scanner sc){
        System.out.print("Enter ID : ");
        int id=sc.nextInt();
        System.out.print("Enter Name : ");
        String name=sc.nextLine();
        System.out.print("Enter Cgpa : ");
        double cgpa=sc.nextDouble();
        list.add(new Students(id,name,cgpa));
        System.out.println("✅ Student added successfully!");
    }
    public void display(){
        for(Students s:list){
            if(list.isEmpty()){
                System.out.println("⚠️ No students found!");
                return;
            }
            else{
                s.display();
            }

        }
    }
    public void search(Scanner sc){
        System.out.print("Enter Student ID to search: ");
        int id=sc.nextInt();
        boolean found=false;
        for(Students s:list){
            if(s.id==id){
                System.out.println("🔍 Found → Name: " +s.name+" | Cgpa: "+s.cgpa);
                found=true;
            }
        }
        if(!found){
            System.out.println("❌ Student not found!");
        }
    }


}
public class StudentManagement {
    public static void main(String[] args){
        Record rec=new Record();
        Scanner sc=new Scanner(System.in);
        System.out.println("====================================\n" +
                "      📘 Student Record System     \n" +
                "====================================");
        System.out.println("1. Add Student\n" +
                "2. Display All Students\n" +
                "3. Search Student by ID\n" +
                "4. Exit\n" +
                "------------------------------------");
        boolean isRunning=true;
        while(isRunning){
            System.out.print("Enter Choice : ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    rec.add(sc);
                    break;
                case 2:
                    rec.display();
                    break;
                case 3:
                    rec.search(sc);
                    break;
                case 4:
                    isRunning=false;
                    System.out.println("👋 Exiting Student Record System... Goodbye!");
                    break;
                default:
                    System.out.println("❌ Invalid choice");
                    break;
            }
        }
        sc.close();
    }
}
