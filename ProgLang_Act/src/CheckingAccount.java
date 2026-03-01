public class CheckingAccount extends Account {
    private static final double transactionFee = 5.0; //5 pesos fee every transaction

    public CheckingAccount (String ownerName, double openingBalance){
        super(ownerName, openingBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0)
            throw new
        IllegalArgumentException("Withdrawal must be positive");
        double total = amount + transactionFee;

        if (total > getBalance()) 
            throw new
        IllegalStateException("Insufficient funds (including fee)");
        setBalance(getBalance() - total);

        addHistory(TransactionType.Transaction_Fee, transactionFee, "Transaction Fee");
    }

    @Override
    public void monthlyProcess() {
        //optional: maintenance rules (no - op)
    }

    public static double getTransactionFee(){
        return transactionFee;
    }
}