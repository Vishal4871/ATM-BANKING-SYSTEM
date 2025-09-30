import java.util.Scanner;

public class ATM {
    private Bank bank;

    public ATM(Bank bank) {
        this.bank = bank;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter user ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        AccountHolder accountHolder = bank.getAccountHolder(userId);
        if (accountHolder != null && accountHolder.validatePin(pin)) {
            System.out.println("Login successful.");
            showMenu(scanner, accountHolder);
        } else {
            System.out.println("Invalid user ID or PIN.");
        }
    }

    private void showMenu(Scanner scanner, AccountHolder accountHolder) {
        while (true) {
            System.out.println("1. Show transaction history");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    showTransactionHistory(accountHolder);
                    break;
                case 2:
                    withdraw(scanner, accountHolder);
                    break;
                case 3:
                    deposit(scanner, accountHolder);
                    break;
                case 4:
                    transfer(scanner, accountHolder);
                    break;
                case 5:
                    System.out.println("Balance: " + checkBalance(accountHolder));
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void showTransactionHistory(AccountHolder accountHolder) {
        System.out.println("Transaction history:");
        for (BankTransaction transaction : accountHolder.getAccount().getTransactionHistory()) {
            System.out.println(transaction);
        }
    }

    private void withdraw(Scanner scanner, AccountHolder accountHolder) {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        accountHolder.getAccount().withdraw(amount);
        System.out.println("Deposit Successful");
        System.out.println("Available Balance: " + checkBalance(accountHolder));

    }

    private void deposit(Scanner scanner, AccountHolder accountHolder) {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        accountHolder.getAccount().deposit(amount);
        System.out.println("Deposit Successful");
        System.out.println("Updated Balance: " + checkBalance(accountHolder));
    }

    private void transfer(Scanner scanner, AccountHolder accountHolder) {
        System.out.print("Enter target account number: ");
        String targetAccountNumber = scanner.next();
        Account targetAccount = findAccount(targetAccountNumber);
        if (targetAccount != null) {
            System.out.print("Enter amount to transfer: ");
            double amount = scanner.nextDouble();
            accountHolder.getAccount().transfer(targetAccount, amount);
        } else {
            System.out.println("Target account not found.");
        }
    }

    private double checkBalance(AccountHolder accountHolder) {
        return accountHolder.getAccount().getBalance();
    }

    private Account findAccount(String accountNumber) {
        for (AccountHolder holder : bank.getAccountHolders().values()) {
            if (holder.getAccount().getAccountNumber().equals(accountNumber)) {
                return holder.getAccount();
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        Account account1 = new Account("12345", 1000);
        Account account2 = new Account("67890", 500);

        AccountHolder holder1 = new AccountHolder("user1", "1234", "Alice", account1);
        AccountHolder holder2 = new AccountHolder("user2", "5678", "Bob", account2);

        bank.addAccountHolder(holder1);
        bank.addAccountHolder(holder2);

        ATM atm = new ATM(bank);
        atm.start();
    }
}
