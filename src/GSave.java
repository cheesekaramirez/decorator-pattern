public class GSave extends BankAccountDecorator{
    private BankAccount bankAcc;
    public GSave(BankAccount decoratedBankAcc){
        super(decoratedBankAcc);
    }

    @Override
    public String showAccountType() {
        return "GSave";
    }

    @Override
    public double getInterestRate() {
        return 2.5;
    }

    @Override
    public double getBalance() {
       return 0;
    }

    @Override
    public double showBenefits() {
        return 0.0;
    }

    @Override
    public double computeBalanceWithInterest() {
        return 0;
    }

    @Override
    public String showInfo() {
       return "w";
}