public class UpSave extends BankAccountDecorator{
    private BankAccount bankAcc;
    public UpSave(BankAccount decoratedBankAcc){
        super(decoratedBankAcc);
    }

    @Override
    public String showAccountType() {
        return "UpSave";
    }

    @Override
    public double getInterestRate() {
        return 4.0;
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