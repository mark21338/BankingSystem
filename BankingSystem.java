import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;

// Represents a bank account. The balance can only change through
// deposit() and withdraw(), which protect it from invalid values.
class Account {

    private final String accountName;
    private BigDecimal balance;

    public Account(String accountName, BigDecimal initialBalance) {
        if (accountName == null || accountName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account name is required.");
        }
        if (initialBalance == null || initialBalance.signum() < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountName = accountName.trim();
        this.balance = initialBalance;
    }

    public String getAccountName() {
        return accountName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    // Adds the amount to the balance. Returns false if the amount is invalid.
    public boolean deposit(BigDecimal amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        balance = balance.add(amount);
        return true;
    }

    // Subtracts the amount from the balance. Returns false if invalid or insufficient.
    public boolean withdraw(BigDecimal amount) {
        if (!isValidAmount(amount) || amount.compareTo(balance) > 0) {
            return false;
        }
        balance = balance.subtract(amount);
        return true;
    }

    // A valid amount is positive and has at most 2 decimal places.
    private boolean isValidAmount(BigDecimal amount) {
        return amount != null
                && amount.signum() > 0
                && amount.stripTrailingZeros().scale() <= 2;
    }
}

public class BankingSystem {

    private static final int OPTION_DISPLAY = 1;
    private static final int OPTION_DEPOSIT = 2;
    private static final int OPTION_WITHDRAW = 3;
    private static final int OPTION_EXIT = 4;

    private static String formatMoney(BigDecimal value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private static void displayAccount(Account account) {
        System.out.println("Account Name: " + account.getAccountName());
        System.out.println("Balance: " + formatMoney(account.getBalance()));
    }

    private static void showMenu() {
        System.out.println("\n===== BANKING SYSTEM =====");
        System.out.println("1. Display Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    // Reads the menu choice. Returns -1 if the input is not a whole number.
    private static int readChoice(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.next());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Reads an amount. Returns null if the input is not a valid number.
    private static BigDecimal readAmount(Scanner scanner) {
        System.out.print("Enter amount: ");
        if (!scanner.hasNext()) {
            return null;
        }
        try {
            return new BigDecimal(scanner.next());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static void handleDeposit(Account account, Scanner scanner) {
        if (account.deposit(readAmount(scanner))) {
            System.out.println("Deposit successful!");
            System.out.println("New Balance: " + formatMoney(account.getBalance()));
        } else {
            System.out.println("Invalid deposit amount. Enter a positive number with up to 2 decimals.");
        }
    }

    private static void handleWithdraw(Account account, Scanner scanner) {
        BigDecimal amount = readAmount(scanner);
        if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful!");
            System.out.println("New Balance: " + formatMoney(account.getBalance()));
        } else if (amount != null && amount.signum() > 0
                && amount.compareTo(account.getBalance()) > 0) {
            System.out.println("Insufficient balance.");
        } else {
            System.out.println("Invalid withdrawal amount. Enter a positive number with up to 2 decimals.");
        }
    }

    public static void main(String[] args) {
        Account account = new Account("John", new BigDecimal("1000.00"));

        try (Scanner scanner = new Scanner(System.in)) {
            int choice = 0;

            do {
                showMenu();

                if (!scanner.hasNext()) {
                    break; // input ended, exit safely
                }
                choice = readChoice(scanner);

                switch (choice) {
                    case OPTION_DISPLAY:
                        displayAccount(account);
                        break;
                    case OPTION_DEPOSIT:
                        handleDeposit(account, scanner);
                        break;
                    case OPTION_WITHDRAW:
                        handleWithdraw(account, scanner);
                        break;
                    case OPTION_EXIT:
                        System.out.println("Thank you for banking!");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != OPTION_EXIT);
        }
    }
}