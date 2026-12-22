
interface Payment{
    void pay(double amount); // or 
    //public abstract void pay(double amount); 

}
class GooglePay implements  Payment{
    @Override
    public void pay(double amount){
        System.out.println(" Payment using Google Pay " + amount);
    } 
}
class PhonePe implements Payment{
    @Override
    public void pay(double amount){
        System.out.println(" Payment using PhonePe " + amount);
    }

}
class CreditCard  implements  Payment{
    @Override
    public void pay(double amount){
        System.out.println("Payment using CreaditCard Pay " + amount);
    }
}
public class InterfacePay {
    public static void main(String[] args) {
        Payment p = new GooglePay();
        p.pay(400);

        Payment p1 = new PhonePe();
        p.pay(300);

        Payment p2 = new CreditCard();
        p.pay(500);


    }
}
