class Payment_{
    void pay(String mode, double amount){
        System.out.println("Paying: "+amount+"via"+mode);
    }
}
class UpiPayment extends Payment_{
    @Override
    void pay(String mode, double amount){
        System.out.println("Zero-fee UPI: "+amount);
    }
}
public class Payment {
    public static void main(String[] args) {
        Payment_ p = new UpiPayment(); // Dynamic dispatch
        p.pay("G-Pay",1200.50);

    } 
}