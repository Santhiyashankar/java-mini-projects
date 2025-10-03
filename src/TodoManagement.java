import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class tasks{
    String t_name;
    String completed;
    tasks(String t_name){
        this.t_name=t_name;
        this.completed=" ";
    }
    public void view(int i){
        System.out.println("["+completed+"] "+i+". "+this.t_name);
    }
    public void markCompleted() {
        this.completed = "X";
    }

}
class tasklist{
    List<tasks> li=new ArrayList<>();
    public void add(Scanner sc){
        System.out.print("Enter task: ");
        sc.nextLine();
        String t_name=sc.nextLine();
        li.add(new tasks(t_name));
        System.out.println("✅ Task added successfully!");
    }
    public void view(){

        if (li.isEmpty()) {
            System.out.println("⚠️ No tasks found!");
            return;
        }
        System.out.println("--- Task List ---");
        int i=1;
       for(tasks t:li){
           t.view(i);
           i++;
       }
    }
    public void search(Scanner sc){
        System.out.print("Enter task number to complete: ");
        int num=sc.nextInt();
        if(num>=1 && num<=li.size()){
            li.get(num-1).markCompleted();
            System.out.println("✅ Task marked as completed!");

        }
        else{
            System.out.println("❌ Invalid task number!");
        }

    }

    public void delete(Scanner sc) {
        System.out.print("Enter task number to delete: ");
        int num=sc.nextInt();
        if(num>=1 && num<=li.size()){
            li.remove(li.get(num-1));
            System.out.println("✅ Task deleted sucessfully!");
        }
        else{
            System.out.println("❌ Invalid task number!");
        }
    }
}
public class TodoManagement {
    public static void main(String[] args){
        tasklist tl=new tasklist();
        Scanner sc=new Scanner(System.in);
        System.out.println("=============================\n" +
                "       ✅ To-Do List\n" +
                "=============================\n" +
                "1. Add Task\n" +
                "2. View Tasks\n" +
                "3. Mark Task as Done\n" +
                "4. Delete Task\n" +
                "5. Exit\n" +
                "-----------------------------");
        boolean isRunning=true;
        while(isRunning){
            System.out.print("Enter choice : ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    tl.add(sc);
                    break;
                case 2:
                    tl.view();
                    break;
                case 3:
                    tl.search(sc);
                    break;
                case 4:
                    tl.delete(sc);
                    break;
                case 5:
                    isRunning=false;
                    System.out.println("👋 Exiting To-Do List... Goodbye!");
                    break;
                default:
                    System.out.println("❌ Inavalid choice!!");
            }

        }
        sc.close();
    }
}
