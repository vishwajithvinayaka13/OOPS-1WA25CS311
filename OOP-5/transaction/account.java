package transaction;
public class account{
    public int acc_no;
    private double balance;
    public account(int acc_no,double balance){
        this.acc_no=acc_no;
        this.balance=balance;
    }
    public void deposit(double amount){
        balance+=amount;
    }
    public void withdraw(double amount){
        if(balance>=amount){
            balance-=amount;
        }
        else{
            System.out.println("Insufficient balance");
        }
    }
    public double getBalance(){
        return balance;
    }
}