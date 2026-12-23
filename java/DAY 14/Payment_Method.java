abstract class Pay{
    String Mode;
    Pay(String Mode){
        this.Mode = Mode;
    }
    abstract void makepay();
}
class UPI extends Pay{
    UPI(){
        super("UPI");
    }
    @Override
    void makepay(){
        System.out.println("Payment  Mode is: "+Mode);
       

    }

}
class CreditCard extends Pay{
    CreditCard(){
        super("Credit Card");
    }
    @Override
    void makepay(){
        System.out.println("Payment  Mode is: "+Mode);
       

    }

}
class NetBanking extends Pay{
    NetBanking(){
        super("NetBanking");
    }
    @Override
    void makepay(){
        System.out.println("Payment  Mode is: "+Mode);
       

    }

}
public class Payment_Method {
    public static void main(String[] args) {
        UPI u = new UPI();
        CreditCard c = new CreditCard();
        NetBanking b = new NetBanking();
        u.makepay();
        c.makepay();
        b.makepay();

    }


}
