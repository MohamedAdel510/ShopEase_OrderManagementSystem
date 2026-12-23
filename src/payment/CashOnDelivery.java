package payment;

public class CashOnDelivery implements PaymentMethod{

    private static final double MaxAmount = 5000;
    @Override
    public String getName() {
        return "Cash on Delivery";
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 25.00d;
    }

    @Override
    public boolean pay(double amount) {
        return amount <= MaxAmount;
    }
}
