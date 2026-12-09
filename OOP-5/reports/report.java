package reports;
import transaction.account;
public class report{
    public void generateReport(account acc){
        System.out.println("Account Number: "+acc.acc_no);
        System.out.println("Balance: "+acc.getBalance());
    }
}