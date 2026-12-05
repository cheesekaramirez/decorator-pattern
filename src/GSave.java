public class GSave extends BankAccountDecorator{
    public GSave(BankAccount decoratedBankAcc){
        super(decoratedBankAcc);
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