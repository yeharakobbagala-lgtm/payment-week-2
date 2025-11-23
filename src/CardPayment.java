public class CardPayment extends Payment{


  String cardNumber;
  String cardHolder;
  String expiry;




    public CardPayment(double amount,String currency,String status,String referenceId,String cardNumber,String cardHolder, String expiry){

            super(amount,currency,status,referenceId);
            this.cardNumber=cardNumber;
            this.cardHolder = cardHolder;
            this.expiry = expiry;
        }







    @Override
    public void validate(String validate) {
        System.out.println("Validating card details...");

    }



    @Override
    public void processPayment() {

    }
}
