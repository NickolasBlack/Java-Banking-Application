import java.util.Calendar;

public class CheckingAccount extends Account{
    /*
        Checking Account Class
        Extends Account. Allows a depositor to make a deposit, withdraw, 
        and clear a check at any time
    */
    private static final double BOUNCE_FEE = 2.50; // Fee for fail clear check
    private static final double LOW_BALANCE_FEE = 1.50; // Fee for low balance
    private static final double LOW_BALANCE_THRESHOLD = 2500.00; // low balance threshold 

    public CheckingAccount(){}; // checking account no args constructor
    public CheckingAccount(
        Depositor depositor, // despositor
        Integer accountNumber, // account Number
        Boolean accountStatus, // account status
        Double accountBalance
   ){
    // Account Class Key word args constructor
        super(
            // Account Class constructor
            depositor, // depositor
            accountNumber, // account number
            "Checking", // account Type
            accountStatus, // account Status
            accountBalance // account Balance
        );
   }
   public CheckingAccount(CheckingAccount otherCheckingAccount){
        // Checking Account copy constructor
        super(otherCheckingAccount); // create copy
    }

   /* Checking Class over written methods */
    public TransactionReceipt withdraw(TransactionTicket transactionTicket)
            throws InsufficientFundsException, InvalidAmountException {
        // compute transaction fee and transaction Totalv
        Double transactionfee =  (accountBalance < LOW_BALANCE_THRESHOLD) ? LOW_BALANCE_FEE : 0.0;
        Double transactionTotal = transactionTicket.getTransactionAmount() + transactionfee;
        if (transactionTotal > accountBalance){
            // Insufficient funds
            throw new InsufficientFundsException(
                "Insufficient Funds w/ transaction fee"
            );
        } else if(accountBalance < LOW_BALANCE_THRESHOLD){
            Double priorAccountBalance = accountBalance; // copy prior account balance
            // With draw with low balance fee
            accountBalance -= transactionTicket.getTransactionAmount() + LOW_BALANCE_FEE;
            // Return transaction receipt
            return new TransactionReceipt(
                transactionTicket, // transaction Ticket
                priorAccountBalance, // pre balance
                accountBalance, // post balance
                true, // success
                ""
            );
        } else {
            // perform normal transaction
            return super.withdraw(transactionTicket);
        }
    }

    // Deposit Method
    public TransactionReceipt deposit(TransactionTicket transactionTicket)
            throws InvalidAmountException {
        // Checking class deposit method. Performs a valid deposit
        return super.deposit(transactionTicket); // super class
    }

    // Clear Check
    public TransactionReceipt clearCheck(Check checkToClear){
        // Checking Account Clear check method clears a check
        Double priorAccountBalance = accountBalance; // copy balance
        Calendar today = Calendar.getInstance(); // time now
        Calendar sixMonthsAgo = (Calendar) today.clone(); // copy today
        sixMonthsAgo.add(Calendar.MONTH, -6); // add six months
        
        // Generate transaction ticket
        TransactionTicket transactionTicket = new TransactionTicket(
            "Clear Check", // transaction type
            accountNumber, // account number
            accountType, // account type
            Calendar.getInstance(), // time now
            checkToClear.getCheckAmount(), // transaction amount
            0 // no cd term
        );

        // Intialize Transaction Receipt
        TransactionReceipt transactionReceipt = new TransactionReceipt();

        // If check is post date
        if (checkToClear.getDateOfCheck().after(today)){
            // generate transaction receipt for post date check
            transactionReceipt = new TransactionReceipt(
                transactionTicket, // transaction ticket
                accountBalance, // pre transaction account balance
                accountBalance, // post transaction account balance
                false, // transaction failed
                "Post-dated Check" // posted dated check
            );
        } else if (checkToClear.getDateOfCheck().before(sixMonthsAgo)){
            // generate transaction receipt for older than six momnths
            transactionReceipt = new TransactionReceipt(
                transactionTicket, // transaction ticket
                accountBalance, // pre transaction balance
                accountBalance, // post transaction balance
                false, // transaction failed
                "Check older than 6 Months"
            );
        } else if (checkToClear.getCheckAmount() > accountBalance){
            // Get account balance and charge fee
            accountBalance -= BOUNCE_FEE; // subtract $2.50

            // Generate transaction receipt
            transactionReceipt = new TransactionReceipt(
                transactionTicket, // transaction ticket
                priorAccountBalance, // pre transaction balance
                accountBalance, // post transaction balance
                false, // transaction failed
                "Insufficient funds - $2.50 fee charged" // reason
            );
        } else {
            // Perform valid transaction 
            accountBalance -= checkToClear.getCheckAmount(); // clear check

            // Generate Calid transaction receipt
            transactionReceipt = new TransactionReceipt(
                transactionTicket, // transaction ticket
                priorAccountBalance, // pre balance
                accountBalance, // account balance
                true, // success
                ""
            );
        }
        // Append receipt and return
        addTransactionReceipt(transactionReceipt); // add receipt
        return transactionReceipt; // return transaction receipt
    }
}
