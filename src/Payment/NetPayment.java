package Payment;

public class NetPayment extends Pay {

    @Override
    public void pay(double amount) {
        System.out.println("Net Payment Successfully");
        System.out.println("Amount Paid: " + amount);
    }
}