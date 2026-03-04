public class BankAccount {
    String accountNumber;
    double balance ;

    //parametrised constructor
    public BankAccount(String accountNumber,double balance){
        this.accountNumber=accountNumber;
        this.balance=balance;

    }
    //methods
    void deposit(double amount){
        this.balance +=amount;
        System.out.println("Deposited money: "+amount);


    }
    void withdraw(double amount){
        if (amount> this.balance){
            System.out.println("Insufficient balance! Withdraw failed.");

        }else{
            this.balance -=amount;
            System.out.println("Withdrawn: "+amount);

        }

    }
    void displayBalance(){
        System.out.println("Account number: "+ accountNumber);
        System.out.println("Current Balance: "+ balance);
    }
    public static void main(String[] args){
        BankAccount account=new BankAccount("B30116",1200000);

        account.displayBalance();
        account.deposit(500000);
        account.withdraw(278990);
        account.withdraw(1700000);
        account.displayBalance();
    }
}