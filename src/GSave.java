public class GSave implements BankAccountDecorator{
    private BankAccount decoratedBankAcc;
    public GSave(BankAccount decoratedBankAcc){
        setBankAccount(decoratedBankAcc);
    }
    

    @Override
    public int getAccountNumber() {
        return decoratedBankAcc.getAccountNumber();
    }

    @Override
    public String getAccountName() {
        return decoratedBankAcc.getAccountName();
    }



    @Override
    public void setBankAccount(BankAccount decoratedBankAcc) {
        this.decoratedBankAcc = decoratedBankAcc;
    }

    @Override
    public String showAccountType() {
        return "GSave";
    }

    @Override
    public double getInterestRate() {
        return 0.025;
    }

    @Override
    public double getBalance() {
       return decoratedBankAcc.getBalance();
    }

    @Override
    public String showBenefits() {
        return "Standard Savings Account + access to GCash Transfer";
    }

    @Override
    public double computeBalanceWithInterest() {
        return getBalance()*(1+getInterestRate());
    }

    @Override
    public String showInfo() {
        return "Account Number: "+decoratedBankAcc.getAccountNumber()+"\n"+
                "Account Name: "+decoratedBankAcc.getAccountName()+"\n";
    }
}