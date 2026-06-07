// Abstract class Payment
abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public abstract void pay();

    public void printAmount() {
        System.out.println("Amount: " + amount);
    }
}

// Interface Refundable
interface Refundable {
    void refund();
}

// CashPayment class
class CashPayment extends Payment {
    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paid by cash: " + amount);
    }
}

// CreditCardPayment class
class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paid by credit card: " + amount);
    }

    @Override
    public void refund() {
        System.out.println("Refunded via credit card: " + amount);
    }
}

// EWalletPayment class
class EWalletPayment extends Payment implements Refundable {
    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paid by e-wallet: " + amount);
    }

    @Override
    public void refund() {
        System.out.println("Refunded via e-wallet: " + amount);
    }
}

// Main class to test
public class Main {
    public static void main(String[] args) {
        Payment[] payments = new Payment[4];
        payments[0] = new CashPayment(100);
        payments[1] = new CreditCardPayment(200);
        payments[2] = new EWalletPayment(150);
        payments[3] = new CashPayment(50);

        for (Payment p : payments) {
            p.pay();
            p.printAmount();
            if (p instanceof Refundable) {
                ((Refundable) p).refund();
            }
            System.out.println("-----------------");
        }
    }
}