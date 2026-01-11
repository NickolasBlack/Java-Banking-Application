import java.io.*;
import java.util.ArrayList; // Import arraylist
import java.util.Calendar;

public class Account {
    /*
        Account Class
        contains a depositor, account number, account Type
        account status, account balance
     */
    protected Depositor depositor; // depositor
    protected Integer accountNumber; // account number
    protected String accountType; // account type
    protected Boolean accountStatus; // account status
    protected Double accountBalance; // accounmt Balance
    protected ArrayList<TransactionReceipt> accountReceipts; // receipts

    public static final int ACCOUNT_RECORD_SIZE =
            Depositor.RECORD_SIZE + 4 + Utilities.ACCT_TYPE_LEN * 2 + 1 + 8;


    public Account(){} // Account No Args Constructor
    public Account(
        Depositor depositor, // depositor
        Integer accountNumber, // account number
        String accountType, // account Type
        Boolean accountStatus, // account status
        Double accountBalance // account balance
    ){
        // Account Key word args constructor
        this.depositor = depositor; // set depositor
        this.accountType = accountType; // set account type
        this.accountNumber = accountNumber; // set account number
        this.accountBalance = accountBalance; // set account balance
        this.accountStatus = accountStatus; // set account Status
        this.accountReceipts = new ArrayList<>(); // intialize receipts
    }
    public Account(Account otherAccount){
        // Account Class copy constructor
        this.depositor = new Depositor(otherAccount.depositor); // copy depositor
        this.accountNumber = otherAccount.accountNumber; // copy account number
        this.accountType = otherAccount.accountType; // account type
        this.accountStatus = otherAccount.accountStatus; // copy account Status
        this.accountBalance = otherAccount.accountBalance; // copy account balance
        this.accountReceipts = new ArrayList<>(otherAccount.accountReceipts); // copy receipts
    }

    /* Account Getter Series */
    public Integer getAccountNumber(){return accountNumber;} // return account number
    public String getAccountType(){return accountType;} // return account type
    public Boolean getAccountStatus(){return accountStatus;} // return account status
    public Double getAccountBalance(){return accountBalance;} // return account balance
    public ArrayList<TransactionReceipt> getAccountReceipts(){
        // initialize copy array
        return new ArrayList<>(accountReceipts); // return copy
    }
    public Depositor getDepositor(){
        // return a copy of depositor
        return new Depositor(depositor);
    }

    /* Account Class Methods */
    // Add transaction receipt method
    public void addTransactionReceipt(TransactionReceipt transactionReceipt){
        if (accountReceipts == null){
            // intialize receipts
            accountReceipts = new ArrayList<>(); 
        }
        accountReceipts.add(transactionReceipt); // add transaction receipt
    }

    // Balance method
    public TransactionReceipt balance(TransactionTicket transactionTicket){
        // Account Balance method. Returns the balance of an account
        // Generate transaction Receipt
        TransactionReceipt transactionReceipt = new TransactionReceipt(
            transactionTicket, // transaction Ticket
            accountBalance, // pre balance
            accountBalance, // post balance
            true, // succes
            "" // no reason
        );
        // add transaction receipt and return 
        addTransactionReceipt(transactionReceipt); // add receipt
        return transactionReceipt; // return receipt
    }

    // Withdraw method
    public TransactionReceipt withdraw(TransactionTicket transactionTicket)
            throws InsufficientFundsException, InvalidAmountException {
        // Account Class withdraw method. withdraws funds from an account and returns a transaction receipt
        // Generate transaction Receipt
        if (transactionTicket.getTransactionAmount() > accountBalance){
            throw new InsufficientFundsException(
                "Insufficient Funds"
            );
        } else if (transactionTicket.getTransactionAmount() < 0){
            throw new InvalidAmountException(
                Utilities.printBalance( // error message
                    transactionTicket.getTransactionAmount()
                ) + " is an invalid amount"
            );
        } else {
            Double priorAccountBalance = accountBalance; // copy balance
            accountBalance -= transactionTicket.getTransactionAmount(); // withdraw
            // Initialize transaction receipt
            TransactionReceipt transactionReceipt = new TransactionReceipt(
                transactionTicket, // transaction ticket
                priorAccountBalance, // pre transaction balance
                accountBalance, // post transaction balance
                true, // success
                ""
            );
            // Add receipt
            addTransactionReceipt(transactionReceipt);
            return transactionReceipt; // return receipt
        }
    }

    public TransactionReceipt deposit(TransactionTicket transactionTicket)
            throws InvalidAmountException {
        // Account Class Deposit Method
        // Generate Transaction Receipt
        if (transactionTicket.getTransactionAmount() <= 0){
            throw new InvalidAmountException(
                Utilities.printBalance( // Error message 
                    transactionTicket.getTransactionAmount()
                ) + " is an invalid amount"
            );
        } else {
            Double priorAccountBalance = accountBalance; // copy balance
            accountBalance += transactionTicket.getTransactionAmount(); // deposit
            
            // Genreate transaction Receipt
            TransactionReceipt transactionReceipt = new TransactionReceipt(
                transactionTicket, // transaction ticket
                priorAccountBalance, // pre balance
                accountBalance, // post balance
                true, // success
                ""
            ); 

            // add receipt
            addTransactionReceipt(transactionReceipt);
            return transactionReceipt; // return receipt
        }
    }

    public TransactionReceipt openAccount(TransactionTicket transactionTicket)
            throws AccountOpenException { // throws account open exception
        // Account open Account Method
        // returns a transaction ticket that the transaction failed
        if(accountStatus == false){
            // close account
            accountStatus = true; // open account

            // Generate transaction receipt
            TransactionReceipt transactionReceipt = new TransactionReceipt(
                transactionTicket, // transaction ticket
                accountBalance, // pre balance
                accountBalance, // post balance
                true, // success
                ""
            );

            // Append receipt 
            addTransactionReceipt(transactionReceipt);
            return transactionReceipt; // return receipt
        } else {
            // throw account Open exception
            throw new AccountOpenException("Account " + accountNumber + " is already open");
        }
        
    }

    public TransactionReceipt closeAccount(TransactionTicket transactionTicket)
            throws AccountClosedException, BalanceRemainingException {
        // Account class close account method
        // returns a receipt that the method failed
        TransactionReceipt transactionReceipt = new TransactionReceipt(); // new receipt
        if (accountBalance > 0){
            // If account has a balance
            throw new BalanceRemainingException(
                "Account " + accountNumber + " has a balance of " +
                Utilities.printBalance(accountBalance)
            );                       
        } else if (accountStatus == false){
            // Throw account closed exception
            throw new AccountClosedException(
                "Account " + accountNumber + " is already closed"
            );
        } else {
            // Perform transaction
            accountStatus = false; // close account

            // Success transaction receipt
            transactionReceipt = new TransactionReceipt(
                transactionTicket, // transaction ticket
                accountBalance, // account Balance
                accountBalance, // account balance
                true, // success
                ""
            );

            // Add receipt 
            addTransactionReceipt(transactionReceipt); // add transaction receipt
            return transactionReceipt; // return transaction receipt
        }
    }

    // Delete account 
    public TransactionReceipt deleteAccount(TransactionTicket transactionTicket)
            throws BalanceRemainingException {
        // Delete account method throws an exeception is an account
        // is deleted but still has a balance
        if (accountBalance > 0){
            throw new BalanceRemainingException(
                "Account " + accountNumber + " has a balance of " +
                Utilities.printBalance(accountBalance)
            );
        } else {
            TransactionReceipt transactionReceipt = new TransactionReceipt(
                // intialize tranaction receipt
                transactionTicket, // transaction ticket
                accountBalance, // pre balance
                accountBalance, // post balance
                true, // success
                ""
            );

            addTransactionReceipt(transactionReceipt);
            return transactionReceipt; // return receipt
        }
    }

    public TransactionReceipt clearCheck(Check checkToClear)
            throws InvalidAccountException, InvalidAmountException,
            InsufficientFundsException, PostDatedCheckException, 
            CheckTooOldException {
        // Account Class clear check method.
        Calendar today = Calendar.getInstance(); // get todats date
        Double priorAccountBalance = accountBalance; // copy balance
        Calendar sixMonthsAgo = (Calendar) today.clone(); // copy today
        sixMonthsAgo.add(Calendar.MONTH, -6); // add six months

        // Intialize transaction ticket
        if (!accountType.equals("CD")){
            throw new InvalidAccountException(
                "Account Number: " + accountNumber + " is not a checking account"
            );
        } else if (checkToClear.getCheckAmount() < 0){
            throw new InvalidAmountException(
                Utilities.printBalance(checkToClear.getCheckAmount()) + 
                " is not a valid amount"
            );
        } else if (accountBalance < checkToClear.getCheckAmount()){
            accountBalance -= 2.50; // Charge $2.50 fee
            throw new InsufficientFundsException( 
                "Insufficient Funds - $2.50 fee charged",
                priorAccountBalance // set prior account balance
            );
        } else if (checkToClear.getDateOfCheck().after(today)) {
            throw new PostDatedCheckException(
                "Post Dated Check: " +
                Utilities.printDate(checkToClear.getDateOfCheck())
            );
        } else if (checkToClear.getDateOfCheck().before(sixMonthsAgo)){
            throw new CheckTooOldException(
                "Check older than six months: " +
                Utilities.printDate(checkToClear.getDateOfCheck())
            );
        } else {
            TransactionTicket transactionTicket = new TransactionTicket(
                "Clear Check", // transaction Type
                checkToClear.getAccountNumber(), // account number
                accountType, // account type
                Calendar.getInstance(), // time now
                checkToClear.getCheckAmount(), // transaction amount
                0
            );

            // Perform transaction
            accountBalance -= checkToClear.getCheckAmount();
            // Initialize transaction receipt
            TransactionReceipt transactionReceipt = new TransactionReceipt(
                transactionTicket, // transaction ticket
                priorAccountBalance, // pre transaction balance
                accountBalance, // post transaction balance
                true, // success
                ""
            );

            // Add receipt
            addTransactionReceipt(transactionReceipt);
            return transactionReceipt; // return receipt
        }
    }

    /* Account Formatter Series */
    // Account Class toString Method
    public String toString(){
        // Account to String method. returns a formatted string of the account
        String accountString = String.format("%-20s %-12s %-10d %-15s %-10s $%,12.2f",
                                depositor.getName().toString(), // {firstName} {lastName}
                                depositor.getSSN(), // Social Security number
                                accountNumber, // account number
                                accountType, // account type
                                printAccountStatus(), // account Status
                                accountBalance // account balance
                                );
        return accountString; // return account string 
    }

    // Account class equal method
    public Boolean equals(Account otherAccount){
        // Account Class Equals method. returns true if two accounts are equal
        if (
            // Depositor equals depositor
            depositor.equals(otherAccount.depositor) &&
            // Account number equal account number
            accountNumber.equals(otherAccount.accountNumber) &&
            // account type equals account type
            accountType.equalsIgnoreCase(otherAccount.accountType)
            ){
                return true; // return true
            } else {
                return false; // return false
            }
    }

    // Print account Status Method
    public String printAccountStatus(){
        // Account Class print Account Status Method. Returns Status string
        if (accountStatus){
            return "Open"; // return open
        } else {
            return "Closed"; // return close
        }
    }

    /* Account Error Generator Series */
    

    // Invalid transaction amount
    public TransactionReceipt invalidTransactionAmount(TransactionTicket transactionTicket){
        // Account class invalid transaction amount method. returns a inavlid transaction amount
        // transaction receipt
        return new TransactionReceipt(
            transactionTicket, // transaction ticket
            accountBalance, // pre balance
            accountBalance, // post balance
            false, // transaction failed
            Utilities.printBalance(transactionTicket.getTransactionAmount()) + 
            " is not a valid amount" // reason for failure
        );
    }

    /* Transaction Receipt Binary File series */
    public String getReceiptFilename() {
        // Return the binary file name of rceipts for the account
        return "Account_" + accountNumber + "_receipts.dat";
    }  

   public void writeToRAF(RandomAccessFile raf) throws IOException {
        depositor.writeToRAF(raf);
        raf.writeInt(accountNumber != null ? accountNumber : -1);
        Utilities.writeFixedString(raf, accountType, Utilities.ACCT_TYPE_LEN);
        raf.writeBoolean(accountStatus != null && accountStatus);
        raf.writeDouble(accountBalance != null ? accountBalance : 0.0);
    }

    public void readFromRAF(RandomAccessFile raf) throws IOException {
        Depositor d = new Depositor();
        d.readFromRAF(raf);
        this.depositor = d;
        this.accountNumber = raf.readInt();
        this.accountType = Utilities.readFixedString(raf, Utilities.ACCT_TYPE_LEN).trim();
        this.accountStatus = raf.readBoolean();
        this.accountBalance = raf.readDouble();
    }

}
