import java.util.*;

public class BankSystem {
    private LinkedList<BankAccount> accounts = new LinkedList<>();
    private Stack<String> history = new Stack<>();
    private Queue<String> billQueue = new LinkedList<>();
    private Queue<BankAccount> accountRequests = new LinkedList<>();
    private Scanner sc = new Scanner(System.in);
    private int nextAccNum = 1;

    public void setupPredefinedAccounts() {
        BankAccount[] arr = {
                new BankAccount(nextAccNum++, "Ali", 150000),
                new BankAccount(nextAccNum++, "Sara", 220000),
                new BankAccount(nextAccNum++, "John", 100000)
        };
        System.out.println("Predefined accounts:");
        for(BankAccount a : arr) System.out.println(a);
    }

    // ===== Main Menu =====
    public void start() {
        setupPredefinedAccounts();
        while(true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1 – Bank 2 – ATM 3 – Admin 4 – Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1 -> bankMenu();
                case 2 -> atmMenu();
                case 3 -> adminMenu();
                case 4 -> { System.out.println("Exit..."); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ===== Bank Menu =====
    private void bankMenu() {
        System.out.println("\n--- Bank Menu ---");
        System.out.println("1 – Open Account 2 – Deposit 3 – Withdraw 4 – Show Accounts");
        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {
            case 1 -> openAccountRequest();
            case 2 -> depositMoney();
            case 3 -> withdrawMoney();
            case 4 -> showAccounts();
            default -> System.out.println("Invalid option");
        }
    }

    private void openAccountRequest() {
        System.out.print("Enter username: ");
        String name = sc.nextLine();
        accountRequests.add(new BankAccount(nextAccNum++, name, 0));
        System.out.println("Request submitted");
    }

    private void depositMoney() {
        BankAccount acc = findAccountByName();
        if(acc == null) return;

        System.out.print("Deposit amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        acc.deposit(amount);
        history.push("Deposit " + amount + " to " + acc.getUsername());
        System.out.println("New balance: " + acc.getBalance());
    }

    private void withdrawMoney() {
        BankAccount acc = findAccountByName();
        if(acc == null) return;

        System.out.print("Withdraw amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        if(acc.withdraw(amount)) {
            history.push("Withdraw " + amount + " from " + acc.getUsername());
            System.out.println("New balance: " + acc.getBalance());
        } else System.out.println("Not enough money");
    }

    private void showAccounts() {
        if(accounts.isEmpty()) { System.out.println("No accounts"); return; }
        int i = 1;
        for(BankAccount a : accounts) System.out.println(i++ + ". " + a);
    }

    private BankAccount findAccountByName() {
        System.out.print("Enter username: ");
        String name = sc.nextLine();
        for(BankAccount a : accounts) {
            if(a.getUsername().equalsIgnoreCase(name)) return a;
        }
        System.out.println("User not found");
        return null;
    }

    // ===== ATM Menu =====
    private void atmMenu() {
        BankAccount acc = findAccountByName();
        if(acc == null) return;

        System.out.println("1 – Balance 2 – Withdraw");
        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {
            case 1 -> System.out.println("Balance: " + acc.getBalance());
            case 2 -> {
                System.out.print("Withdraw amount: ");
                double amount = sc.nextDouble();
                sc.nextLine();
                if(acc.withdraw(amount)) {
                    history.push("ATM Withdraw " + amount + " from " + acc.getUsername());
                    System.out.println("Done. Balance: " + acc.getBalance());
                } else System.out.println("Not enough money");
            }
            default -> System.out.println("Invalid option");
        }
    }

    // ===== Admin Menu =====
    private void adminMenu() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1 – Process Account Requests 2 – Bill Queue 3 – History 4 – Show Requests");
        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {
            case 1 -> processAccountRequests();
            case 2 -> billQueueMenu();
            case 3 -> showHistory();
            case 4 -> showRequests();
            default -> System.out.println("Invalid option");
        }
    }

    private void processAccountRequests() {
        if(accountRequests.isEmpty()) { System.out.println("No requests"); return; }
        BankAccount acc = accountRequests.poll();
        accounts.add(acc);
        System.out.println("Account created: " + acc.getUsername());
    }

    private void billQueueMenu() {
        System.out.println("1 – Add Bill 2 – Process Bill 3 – Show Bills");
        int choice = sc.nextInt(); sc.nextLine();
        switch(choice) {
            case 1 -> {
                System.out.print("Bill name: ");
                String bill = sc.nextLine();
                billQueue.add(bill);
                System.out.println("Bill added");
            }
            case 2 -> {
                if(!billQueue.isEmpty()) System.out.println("Processing: " + billQueue.poll());
                else System.out.println("No bills");
            }
            case 3 -> System.out.println("Bill queue: " + billQueue);
            default -> System.out.println("Invalid option");
        }
    }

    private void showHistory() {
        if(!history.isEmpty()) {
            System.out.println("Last transaction: " + history.peek());
            System.out.println("Undo: " + history.pop());
        } else System.out.println("No history");
    }

    private void showRequests() {
        if(accountRequests.isEmpty()) System.out.println("No pending requests");
        else accountRequests.forEach(a -> System.out.println(a.getUsername()));
    }
}
