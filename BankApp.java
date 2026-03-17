import java.util.ArrayList;

class Account {
    String accountHolder;
    double balance;

    Account(String name, double balance) {
        this.accountHolder = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(accountHolder + " deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(accountHolder + " withdrew: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}


class SavingsAccount extends Account {

    double interestRate = 4.0;

    SavingsAccount(String name, double balance) {
        super(name, balance);
    }

    void addInterest() {
        double interest = (balance * interestRate) / 100;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }
}


public class BankApp {
    public static void main(String[] args) {

        
        ArrayList<String> names = new ArrayList<>();

        
        names.add("Kowshik");
        names.add("Madhan");
        names.add("Sekar");

        
        System.out.println("Account Holders:");
        for (String name : names) {
            System.out.println(name.toUpperCase()); // convert to uppercase
        }

        System.out.println("\n--- Account Operations ---");

        SavingsAccount acc1 = new SavingsAccount("Kowshik", 5000);

        acc1.deposit(2000);
        acc1.withdraw(1500);
        acc1.addInterest();
        acc1.display();

        
        System.out.println("\nString Operation Example:");
        String checkName = acc1.accountHolder;

        if (checkName.startsWith("K")) {
            System.out.println("Name starts with K");
        }

        System.out.println("Length of name: " + checkName.length());
    }
}