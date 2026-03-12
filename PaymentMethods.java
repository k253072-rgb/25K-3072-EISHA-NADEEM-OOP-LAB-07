package LabTask07;
class Payment{
    void processPayment(){
        System.out.println("Payment proceeded");
    }
}
class CreditCard extends Payment{
    void processPayment(){
        System.out.println("Payment proceeded via Credit Card");
    }
}
class DebitCard extends Payment{
    void processPayment(){
        System.out.println("Payment proceeded via Debit Card");
    }
}
class Paypal extends Payment{
    void processPayment(){
        System.out.println("Payment proceeded via Pay Pal");
    }
}
public class PaymentMethods {
    public static void main(String[] args){
        Payment p1 = new CreditCard();
        p1.processPayment();
        Payment p2 = new DebitCard();
        p2.processPayment();
        Payment p3 = new Paypal();
        p3.processPayment();
    }
}
