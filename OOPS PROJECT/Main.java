import java.util.Scanner;

class Wallet {
    private double balance = 1000;   // initial balance
    static double cashback = 0.05;  // 5%

    void deposit(double amount) {
        balance += amount;
        double cb = amount * cashback;
        balance += cb;
        System.out.println("Deposited Successfully!");
        System.out.println("Cashback: " + cb);
    }

    void withdraw(double amount) {
        try {
            if (amount > balance) {
                throw new Exception("Low Balance!");
            }
            balance -= amount;
            System.out.println("Withdraw Successful!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    void showBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Wallet w = new Wallet();

        int choice;

        do {
            System.out.println("\n---- Digital Wallet ----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                w.deposit(amt);
            } 
            else if (choice == 2) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                w.withdraw(amt);
            } 
            else if (choice == 3) {
                w.showBalance();
            } 
            else if (choice == 4) {
                System.out.println("Thank You!");
            } 
            else {
                System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}