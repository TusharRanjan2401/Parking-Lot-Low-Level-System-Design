package paymentStrategy;

public class CashPayment implements PaymentMode{
    @Override
    public void processPayment(double amount) {
        System.out.println("Payment through cash done with amount"+amount);
    }
}
