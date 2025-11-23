public abstract class Payment implements Payable {

    double amount;
    String currency;
    String status;
    String referenceId;

    public  Payment(double amount,String currency,String status,String referenceId){
        this.amount = amount;
        this.currency = currency;
        this.status = status;
        this.referenceId = referenceId;
}




    @Override
    public void validate(String validate) {

        System.out.println("confirm availability");

    }



    @Override
    public void getReference(String id, int birthYear) {

        System.out.println("Reference Id is - " + this.referenceId );


    }

    public abstract void processPayment();

    public void generateReceipt(){

        System.out.println("----- Receipt -----");
        System.out.println("Amount: " + amount + " " + currency);
        System.out.println("Status: " + status);
        System.out.println("Reference ID: " + referenceId);
        System.out.println("-------------------");

    }
}


