public class DebitCardPayment extends CardPayment implements Discount {

    double discountedAmount;

    public DebitCardPayment(double amount, String currency, String status, String referenceId, String cardNumber,String cardHolder, String expiry) {
        super(amount, currency, status, referenceId, cardNumber,cardHolder, expiry);

        this.discountedAmount = amount;
    }

    @Override
    public double applyDiscount(double percent) {

        discountedAmount = amount * (1 - percent / 100.0);
        return discountedAmount;


    }

    public double finalAmount() {

        return discountedAmount;

    }

    @Override
    public void processPayment() {

        System.out.println("Processing debit card payment...");

    }
}
