//develop a java program to create a package transaction containing a class account with members account number and balance. Include methods for deposit and withdrawel. Create another package reports containing a class to generate transaction reports. Import both packages into a main application
//fileone.java
package transaction;
public class account{
    private int acc_no;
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
//file two.java
package reports;
import transaction.account;
public class report{
    public void generateReport(account acc){
        System.out.println("Account Number: "+acc.acc_no);
        System.out.println("Balance: "+acc.getBalance());
    }
}
//file three.java
import transaction.account;
import reports.report;
public class BankApp{
    public static void main(String[] args){
        account acc=new account(12345,1000);
        acc.deposit(500);
        acc.withdraw(200);
        report r=new report();
        r.generateReport(acc);
    }
}