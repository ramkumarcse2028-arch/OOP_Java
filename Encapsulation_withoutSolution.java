
class BankAccount{
    public double balance = 1000;
}
public class Encapsulation_withoutSolution {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();
        
        System.out.println(account.balance);

        account.balance = -5000;

        System.out.println(account.balance);
    }
}
