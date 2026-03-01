public class Transaction {
    private final TransactionType type;
    private final double amount;
    private final String note;
    private final double resultingBalance;

    public Transaction (TransactionType type, double amount, String note, double resultingBalance){
        this.type = type;
        this.amount = amount;
        this.note = note;
        this.resultingBalance = resultingBalance;
    }

    @Override
    public String toString() {
        return String.format("%s | amount = %.2f | %s | balance = %.2f",
        type, amount, note, resultingBalance);
    }
}