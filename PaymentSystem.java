public class PaymentSystem {
    private double balance = 1000.0; // example balance

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds. Current balance: " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful. New balance: " + balance);
    }

    public static void main(String[] args) {
        PaymentSystem ps = new PaymentSystem();
        try {
            ps.withdraw(500);
            ps.withdraw(600); // This will throw exception
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}
