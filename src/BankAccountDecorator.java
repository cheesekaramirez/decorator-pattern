public abstract class BankAccountDecorator implements BankAccount{
    protected BankAccount decoratedBankAcc;
    public BankAccountDecorator(BankAccount decoratedBankAcc){
        setBankAccount(decoratedBankAcc);
    }

    private void setBankAccount(BankAccount decoratedBankAcc){
        this.decoratedBankAcc = decoratedBankAcc;
    }
}