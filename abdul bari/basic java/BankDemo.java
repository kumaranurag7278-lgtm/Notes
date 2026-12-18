class BankAccount{
//    Fields
    String owner ;
    double balance;
//    methods
    void deposit(double amount){
        if(amount >0){
            balance += amount;
            System.out.print("Owenr"+" deposited $"+ amount + " | Balance"+ balance);
        }
    }

    void withdrawl(double amount){
        if(amount<=balance&& amount > 0){
            balance -= amount;
            System.out.print(owner + " withdrew $" + amount + " | Balance: $" + balance);
        }
        else{
            System.out.print("insufficient fund for "+ owner);
        }
    }
}

public class BankDemo{
    public static void main (String[] args){
        BankAccount acc1 = new BankAccount();
        acc1.owner="suraj";
        acc1.balance = 5000;
        acc1.deposit(10000);
        acc1.withdrawl(5500);
        System.out.println("_____");

        BankAccount acc2 = new BankAccount();
        acc2.owner = "Anurag";
        acc2.balance = 5000;
        acc2.deposit(500);
        acc2.withdrawl(5500);
    }

}

