import java.util.Scanner;

public class BankAccount extends Bank {
    public static void main(String[] args) {
        System.out.println("Welcome, To SBI Bank!");

        BankAccount obj = new BankAccount();

        System.out.println(obj.getName());
       
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Password : ");

        int password = sc.nextInt();

        boolean running = true;

        while (running) {
            if (password == obj.getPass()) {
            System.out.println("=====Welcome " + obj.getName() + " =====");
             System.out.println("1. Check Balance");
             System.out.println("2. Deposit Balance");
             System.out.println("3. Withdraw Balance");
             System.out.println("4. Change Name");
             System.out.println("5. Exit");
            System.out.println("======================");
            System.out.println("Name : " + obj.getName() + " Balance : " + obj.getBalance());
            System.out.println("Enter Your Input : ");

            int input = sc.nextInt();

            switch (input) {
                case 1:
                    System.out.println("Your Balance : " + obj.getBalance());
                    break;
                case 2:
                    System.out.println("Enter Amount to Deposit: ");
                    double deposit = sc.nextDouble();

                   obj.setBalance(obj.getBalance() + deposit);

                   System.out.println("Your Ammount Has Been Deposit Successfully !");
                   break;
                case 3:
                    System.out.println("Enter Amount to Withdraw: ");
                    double withdraw = sc.nextDouble();

                    obj.setBalance(obj.getBalance() - withdraw);

                    System.out.println("Your Amount Has Been Withdraw Successfully !");
                    break;
                case 4:
                    System.out.println("Enter New Name to Change: ");
                    String name = sc.next();

                    obj.setName(name);
                    System.out.println("Your Name Change Successfully !");
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank You For Banking With SBI !");
                    break;
            
                default:
                    System.out.println("Invalid Input, Enter Valid Input !");
                    break;
            }
        } else {
            System.out.println("Password is Incorrect");
        }

        }



    }
}

class Bank {
    private String name = "Akshay Gohrava";
    private int pass = 5457;
    private double balance = 1000;

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public int getPass(){
        return pass;
    }
    public void setPass(int pass){
        this.pass = pass;
    }

    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }

}