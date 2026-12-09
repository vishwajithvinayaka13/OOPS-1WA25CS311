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