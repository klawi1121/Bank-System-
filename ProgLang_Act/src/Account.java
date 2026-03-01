import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private static int NEXT_ID = 1000;
    private final List<Transaction> history = new ArrayList<>();
    private AccountStatus status = AccountStatus.ACTIVE;

    private final int accountID;
    private final String ownerName;
    private double balance;

    public Account (String ownerName, double openingBalance){ 
        if(openingBalance < 0)
            throw new
        IllegalArgumentException("Opening balance cannot be negative");

        this.accountID = NEXT_ID++;
        this.ownerName = ownerName;
        this.balance = openingBalance;
    }

    //getters
    public int getAccountId() { return accountID; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }

    protected void setBalance(double newBalance) { this.balance = newBalance; }
    public AccountStatus geStatus() { return status; }

    public void addHistory(TransactionType type, double amount, String note){
        history.add(new Transaction(type, amount, note, balance));
    } 

    public void printHistory() {
        if (history.isEmpty()){
            System.out.println("No Transactions yet");
            return;
        }
        for (Transaction t : history) {
            System.out.println(t);
        }
    }

    public void close(){
        if(balance != 0)
            throw new
        IllegalStateException("Balance must be zero before closing");
        status = AccountStatus.CLOSED;
    }

    public void deposit(double amount) {
        if (status == AccountStatus.CLOSED)
            throw new
        IllegalStateException("Account is closed");

        if (amount <= 0)
            throw new
        IllegalArgumentException("Deposit must be positive.");
        balance += amount;
        addHistory(TransactionType.Deposit, amount, "Cash Deposit");
    }

    public void withdraw(double amount) {
        if (status == AccountStatus.CLOSED)
            throw new
        IllegalStateException("Account is closed");

        if (amount <= 0)
            throw new
        IllegalArgumentException("Withdrawal must positive");
        if (amount > balance)
            throw new
        IllegalStateException("Insufficient funds");
        balance -= amount;
        addHistory(TransactionType.Withdraw, amount, "Cash Withdrawal");
    }

    public abstract void monthlyProcess();

    @Override
    public String toString() {
        return String.format(
            "%s (id = %d, owner = '%s', balance = %.2f)",
            getClass().getSimpleName(),
            accountID,
            ownerName,
            balance,
            status
        );
    }    
}