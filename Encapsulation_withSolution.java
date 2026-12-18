
class BankAccount{
    private double balance = 50000;

    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){

        if(balance >= 0){
            this.balance = balance;
        }
        else {
            System.out.println("Invalid balance");
        }
    }
}

public class Encapsulation_withSolution {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // Accessing balance using getter
        System.out.println(account.getBalance());

        // Modifying balance using setter
        account.setBalance(60000);

        System.out.println(account.getBalance());

        // Trying to assign negative balance
        account.setBalance(-10000);

        System.out.println(account.getBalance());

    }

    
}
