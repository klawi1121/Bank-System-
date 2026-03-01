import java.util.Scanner;

public class Module6OOPLab {
    private static final Scanner sc = new Scanner(System.in);

    public static void main (String[] args){
        // required self-checks (enable assertions with -ea)
        SavingsAccount s = new SavingsAccount("Alice",1000);
        s.monthlyProcess();
        assert Math.round(s.getBalance() * 100) / 100.0 == 1010.00 : "Savings interest failed";

        CheckingAccount c = new CheckingAccount("Bob", 100);
        c.withdraw(20);
        assert Math.round(c.getBalance() * 100) / 100.0 == 75.00 : "Checking fee logic failed";

        boolean threw = false;
        try { c.withdraw(1000); } 
        catch (IllegalStateException ex) { threw = true; }
        assert threw : "Should throw on insufficient funds";

        //CLI Driver
        Bank bank = new Bank();
        while (true) {
            System.out.println("");
            System.out.println("");
            System.out.println("=====BANK MENU=====");
            System.out.println("1.) Open Savings        2.) Open Checking");
            System.out.println("3.) Deposit             4.) Withdraw");
            System.out.println("5.) Transfer            6.) List");
            System.out.println("7.) Month End           8.) History");
            System.out.println("9.) Close Account       10.) Exit");
            System.out.print("Choose[1-10]: ");
            String choice = sc.nextLine().trim();
            try{
                switch (choice) {
                    case "1":
                        System.out.print("Owner name: ");
                        String n1 = sc.nextLine();

                        System.out.print("Opening Balance: ");
                        double ob1 = Double.parseDouble(sc.nextLine());

                        int id1 = bank.openSavings(n1, ob1);
                        System.out.println("Open Savings ID: " + id1);
                        System.out.print("You have " + SavingsAccount.getInterestRate() + " Interest Rate per month");

                        break;
                    
                    case "2":
                        System.out.print("Owner name: ");
                        String n2 = sc.nextLine();

                        System.out.print("Opening Balance: ");
                        double ob2 = Double.parseDouble(sc.nextLine());

                        int id2 = bank.openChecking(n2, ob2);
                        System.out.println("Open Checking ID: " + id2);
                        System.out.println("You have " + CheckingAccount.getTransactionFee() + " Transaction fee for every transaction that you have");

                        break;

                    case "3":
                        System.out.print("Account ID: ");
                        int did = Integer.parseInt(sc.nextLine());

                        System.out.print("Amount: ");
                        double da = Double.parseDouble(sc.nextLine());

                        Account daA = bank.find(did);
                        if (daA == null)
                            throw new
                        IllegalArgumentException("Not found");
                        daA.deposit(da);
                        System.out.println("Deposited");

                        break;

                    case "4":
                        System.out.print("Account ID: ");
                        int wid = Integer.parseInt(sc.nextLine());

                        System.out.print("Amount: ");
                        double wa = Double.parseDouble(sc.nextLine());

                        Account waA = bank.find(wid);
                        if (waA == null)
                            throw new
                        IllegalArgumentException("Not found");
                        waA.withdraw(wa);
                        System.out.println("Withdrawn");

                        break;

                    case "5":
                        System.out.print("From ID: ");
                        int from = Integer.parseInt(sc.nextLine());

                        System.out.print("To ID: ");
                        int to = Integer.parseInt(sc.nextLine());
                        
                        System.out.print("AMount: ");
                        double amt = Double.parseDouble(sc.nextLine());

                        bank.transfer(from, to, amt);
                        System.out.println("Transferred");

                        break;

                    case "6":
                        bank.listAccounts();
                        break;

                    case "7":
                        bank.processMonthEnd();
                        System.out.println("Month-end processing complete");
                        break;

                    case "8":
                        System.out.print("Account ID: ");
                        int hid = Integer.parseInt(sc.nextLine());

                        Account ha = bank.find(hid);
                            if (ha == null)
                                throw new 
                            IllegalArgumentException("Not found");

                            System.out.println("=== HISTORY for ID " + hid + " ===");
                            ha.printHistory();

                        break;

                    case "9":
                        System.out.print("Account ID: ");
                        int cid = Integer.parseInt(sc.nextLine());

                        Account ca = bank.find(cid);
                            if (ca == null)
                                throw new 
                            IllegalArgumentException("Not found");

                            ca.close();
                            System.out.println("Account closed.");
                           
                        break;

                    case "10":
                        System.out.println("Goodbye!");
                        return;
                    
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numeric input");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
