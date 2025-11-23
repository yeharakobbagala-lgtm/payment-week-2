public class Main {

    public static void main(String[] args) {

        CashOnDelivery p1= new CashOnDelivery(122,"LKR","pending","cd-234");
        BankTransfer p2 = new BankTransfer(233,"kht","pending","567","hnb","657","657");
        DebitCardPayment d1= new DebitCardPayment(23,"dd,","f","344","333","ghh","4.3");
        DebitCardPayment d2= new DebitCardPayment(23,"dd,","f","344","333","ghh","4.3");
        // Testing COD
//
       p1.processPayment();
       p1.generateReceipt();

        // Testing Bank Transfer

        p2.processPayment();
        p2.generateReceipt();
//
//        // Testing Credit Card with Discount
        d1.applyDiscount(10);
        System.out.println("Credit card final amount: " + d1.finalAmount());
//
//        // Testing Debit Card with Discount
        d2.applyDiscount(5);
        System.out.println("Debit card final amount: " + d2.finalAmount());
   }
}
