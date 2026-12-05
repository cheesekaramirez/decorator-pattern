public class UpSave extends BankAccountDecorator{
    public UpSave(BankAccount decoratedBankAcc){
        super(decoratedBankAcc);
    }

    @Override
    public String showAccountType() {
        return "UpSave";
    }

    @Override
    public double getInterestRate() {
        return 0.04;
    }

    @Override
    public double getBalance() {
       return decoratedBankAcc.getBalance();
    }

    @Override
    public String showBenefits() {
        return "Standard Savings Account + with Insurance";
    }

    @Override
    public double computeBalanceWithInterest() {
        return decoratedBankAcc.computeBalanceWithInterest();
    }

    @Override
    public String showInfo() {
       return decoratedBankAcc.showInfo();
    }
}