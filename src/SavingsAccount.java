public class SavingsAccount implements BankAccount{
    private int accountNumber;
    private String accountName;
    private double balance;

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    
    public void setBalance(double balance) {
        this.balance = balance;
    }


    @Override
    public String showAccountType() {
        return "Standard Savings Account";
    }

    @Override
    public double getInterestRate() {
        return 0.01;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public String showBenefits() {
        return "Standard Savings Account";
    }

    @Override
    public double computeBalanceWithInterest() {
        double simpleInterest = balance*(1+getInterestRate());
        return balance+simpleInterest;
    }

    @Override
    public String showInfo() {
        return "Account Number: "+accountNumber+"\n"+
                "Account Name: "+accountName+"\n"+
                "Account Type: "+showAccountType()+"\n"+
                "Interest Rate: "+getInterestRate()+"\n"+
                "Balance: "+getBalance()+"\n"+
                "Balance After a Year: "+computeBalanceWithInterest()+"\n"+
                "Benefits: "+showBenefits()+"\n";
    }

    
}
