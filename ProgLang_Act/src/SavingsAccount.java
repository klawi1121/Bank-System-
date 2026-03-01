public class SavingsAccount extends Account {
    private static final double interestRate = 0.01; //1% per month

    public SavingsAccount (String ownerName, double openingBalance){
        super(ownerName, openingBalance);
    }

    @Override
    public void monthlyProcess() {
        double interest = getBalance() * interestRate;
        setBalance(getBalance() + interest);
        addHistory(TransactionType.Interest_Rate, interest, "Monthly Interest");
    }

    public static double getInterestRate() {
        return interestRate;
    }

}