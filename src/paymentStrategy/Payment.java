package paymentStrategy;

public class Payment {
    private double amount;
    private PaymentMode paymentMode;

    public Payment(double amount, PaymentMode paymentMode){
        this.amount = amount;
        this.paymentMode = paymentMode;
    }

    public void processPayment(){
        if(amount>0){
            paymentMode.processPayment(amount);
        }else{
            System.out.println("Payment not done!");
        }
    }
}
