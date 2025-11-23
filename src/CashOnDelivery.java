public class CashOnDelivery extends Payment {

    String deliveryAddress;

    public CashOnDelivery(double amount,String currency,String status,String referenceId ){
        super(amount,currency,status,referenceId);
        this.deliveryAddress=deliveryAddress;
    }

    @Override
    public void processPayment() {

        System.out.println("Validating address for Cash on Delivery...");

    }

    @Override
    public void validate(String validate) {

        System.out.println("Payment will be collected at delivery.");
    }


}
