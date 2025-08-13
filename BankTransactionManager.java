import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Transaction {
    String type; // Deposit or Withdrawal
    double amount;

    Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return type + " of ₹" + String.format("%.2f", amount);
    }
}

class BankAccount {
    private String accountHolder;
    private double balance;
    private List<Transaction> transactions;

    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        transactions.add(new Transaction("Initial Deposit", initialBalance));
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than 0.");
            return;
        }
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
        System.out.println("₹" + amount + " deposited successfully.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than 0.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }
        balance -= amount;
        transactions.add(new Transaction("Withdrawal", amount));
        System.out.println("₹" + amount + " withdrawn successfully.");
    }

    public void displayBalance() {
        System.out.println("Current Balance: ₹" + String.format("%.2f", balance));
    }

    public void displayTransactions() {
        System.out.println("\nTransaction History for " + accountHolder + ":");
        for (Transaction t : transactions) {
            System.out.println("- " + t);
        }
    }
}

public class BankTransactionManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Deposit Amount: ");
        double initial = sc.nextDouble();

        BankAccount account = new BankAccount(name, initial);

        while (true) {
            System.out.println("\n---- Bank Menu ----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. View Transactions");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ₹");
                    account.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ₹");
                    account.withdraw(sc.nextDouble());
                    break;
                case 3:
                    account.displayBalance();
                    break;
                case 4:
                    account.displayTransactions();
                    break;
                case 5:
                    System.out.println("Thank you for banking with us!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
