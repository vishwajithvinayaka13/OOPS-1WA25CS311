// Program combining Package, Interface, Abstract Class, and Exception Handling
package LAB6;

import java.util.Scanner;

// 1. Custom Exceptions (Exception Handling)
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// 2. Interface
interface Payable {
    void pay(double amount) throws InvalidAmountException, InsufficientBalanceException;
    void displayReceipt(double amount);
}

// 3. Abstract Class implementing the Interface
abstract class DigitalWallet implements Payable {
    protected String ownerName;
    protected double balance;

    public DigitalWallet(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    // Abstract method (subclasses must define their own payment method name)
    public abstract String getPaymentMethod();

    // Concrete method shared by all wallets
    public double getBalance() {
        return balance;
    }

    @Override
    public void displayReceipt(double amount) {
        System.out.println("--- Receipt ---");
        System.out.println("Owner: " + ownerName);
        System.out.println("Method: " + getPaymentMethod());
        System.out.println("Paid: Rs. " + amount);
        System.out.println("Remaining Balance: Rs. " + balance);
    }
}

// 4. Concrete Subclass 1
class UPIWallet extends DigitalWallet {
    public UPIWallet(String ownerName, double balance) {
        super(ownerName, balance);
    }

    @Override
    public String getPaymentMethod() {
        return "UPI";
    }

    @Override
    public void pay(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than 0.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Not enough balance! Available: Rs. " + balance);
        }
        balance -= amount;
        displayReceipt(amount);
    }
}

// 5. Concrete Subclass 2
class CardWallet extends DigitalWallet {
    private static final double FEE_RATE = 0.02; // 2% card fee

    public CardWallet(String ownerName, double balance) {
        super(ownerName, balance);
    }

    @Override
    public String getPaymentMethod() {
        return "Card (2% fee)";
    }

    @Override
    public void pay(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than 0.");
        }
        double total = amount + (amount * FEE_RATE);
        if (total > balance) {
            throw new InsufficientBalanceException(
                "Need Rs. " + total + " (with 2% fee), but balance is Rs. " + balance
            );
        }
        balance -= total;
        displayReceipt(total);
    }
}

// 6. Main Class
public class two {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Using parent abstract class / interface reference (polymorphism)
        DigitalWallet upi = new UPIWallet("Zameer", 1000);
        DigitalWallet card = new CardWallet("Zameer", 1000);

        boolean running = true;
        while (running) {
            System.out.println("\n=== Smart Wallet Menu ===");
            System.out.println("1. Pay via UPI (Balance: Rs. " + upi.getBalance() + ")");
            System.out.println("2. Pay via Card (Balance: Rs. " + card.getBalance() + ")");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            String choice = sc.nextLine();

            if (choice.equals("3")) {
                running = false;
                System.out.println("Exiting Smart Wallet.");
                continue;
            }

            DigitalWallet selectedWallet;
            if (choice.equals("1")) {
                selectedWallet = upi;
            } else if (choice.equals("2")) {
                selectedWallet = card;
            } else {
                System.out.println("Invalid option. Choose 1, 2, or 3.");
                continue;
            }

            try {
                System.out.print("Enter amount to pay: ");
                double amount = Double.parseDouble(sc.nextLine());
                Payable payment = selectedWallet;
                payment.pay(amount);

            } catch (NumberFormatException e) {
                System.err.println("Input Error: Please enter a valid numeric amount.");
            } catch (InvalidAmountException e) {
                System.err.println("Validation Error: " + e.getMessage());
            } catch (InsufficientBalanceException e) {
                System.err.println("Payment Failed: " + e.getMessage());
            } finally {
                System.out.println("Status: Transaction check complete.");
            }
        }
        sc.close();
    }
}

