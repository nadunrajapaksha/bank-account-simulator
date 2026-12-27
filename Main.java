import java.util.Scanner;

class BankAccount {
    private final String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double openingBalance) {
        this.accountHolder = accountHolder;
        this.balance = Math.max(0, openingBalance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }
        balance += amount;
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    public void displayDetails() {
        System.out.printf("Account holder: %s%nBalance: Rs. %.2f%n", accountHolder, balance);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Account holder name: ");
        String name = scanner.nextLine();
        BankAccount account = new BankAccount(name, 1000);

        while (true) {
            System.out.println("\n1. Deposit  2. Withdraw  3. View account  4. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Amount: ");
                        account.deposit(Double.parseDouble(scanner.nextLine()));
                        break;
                    case "2":
                        System.out.print("Amount: ");
                        account.withdraw(Double.parseDouble(scanner.nextLine()));
                        break;
                    case "3":
                        account.displayDetails();
                        break;
                    case "4":
                        System.out.println("Thank you.");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
