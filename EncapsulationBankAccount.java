
class BankAccount{
    private double balance = 10000;

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
        }
        else{
            System.out.println("Invalid withdraw");
        }
    }

    public void displayBalance(){
        System.out.println("Balance: " + balance);
    }

}

public class EncapsulationBankAccount {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        account.deposit(5000);

        account.withdraw(2000);

        account.displayBalance(); 
    
    }
   
}
