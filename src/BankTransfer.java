public class BankTransfer extends Payment {

    String bankName;
    String accountNumber;
    String referenceCode;

    public BankTransfer(int amount,String currency,String status,String referenceId,String bankName,String accountNumber,String referenceCode){
        super(amount,currency,status,referenceId);

        this.bankName=bankName;
        this.accountNumber=accountNumber;
        this.referenceCode=referenceCode;
    }

    @Override
    public void processPayment() {

        System.out.println("Processing bank transfer...");
    }
    @Override
    public void validate(String validate) {
        System.out.println("Validating bank account details...");


    }
}
