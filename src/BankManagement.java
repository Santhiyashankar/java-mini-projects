import java.util.Scanner;

class Account{

    double bal;
    public void deposit(Scanner sc){
        System.out.print("Enter amount: ");
        double amt=sc.nextDouble();
        if (amt <= 0) {
            System.out.println("❌ Enter a valid amount!");
            return;
        }
        bal+=amt;
        System.out.println("✅ Deposited: "+amt);
        System.out.println("Current Balance: "+bal);
    }
    public void withdraw(Scanner sc){
        System.out.print("Enter amount: ");
        double amt=sc.nextDouble();
        if (amt <= 0) {
            System.out.println("❌ Enter a valid amount!");
            return;
        }
        if(amt>bal){
            System.out.println("❌ Insufficient balance!");
        }
        else{
            bal-=amt;
            System.out.println("✅ Withdrawn: "+amt);
            System.out.println("Current Balance: "+bal);
        }
    }
    public void checkbal(){
        System.out.println("💰 Current Balance: "+bal);
    }

}
public class BankManagement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Account ac=new Account();
        System.out.println("=============================\n" +
                "   🏦 Bank Account System\n" +
                "=============================\n" +
                "1. Deposit Money\n" +
                "2. Withdraw Money\n" +
                "3. Check Balance\n" +
                "4. Exit\n" +
                "-----------------------------");
        boolean isrunning=true;
        while(isrunning){
            System.out.print("Enter choice : ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    ac.deposit(sc);
                    break;
                case 2:
                    ac.withdraw(sc);
                    break;
                case 3:
                    ac.checkbal();
                    break;
                case 4:
                    isrunning=false;
                    System.out.println("👋 Exiting Bank System... Goodbye!");
                    break;
                default:
                    System.out.println("❌ Invalid Choice");
                    break;

            }
        }
        sc.close();
    }
}
