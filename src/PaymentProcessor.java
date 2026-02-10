public class PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Processing payment of $" + amount + " via standard method.");
    }
    public void processPayment(Bitcoin bitcoin, double amount) {
        System.out.println("Processing payment of $" + amount + " via Bitcoin.");
    }
}
