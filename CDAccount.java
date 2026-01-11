import java.util.Calendar;

public class CDAccount extends Account {
    /*
     * CD Account Class
     * contains a maturity date and term of CD
     * only allows a valid withdrawl if maturity date is yet reached
     */
    private Calendar maturityDate; // maturity date
    private Integer CDTerm; // CD term

    // CD Account constructor series
    public CDAccount(){
        maturityDate = Calendar.getInstance(); // initialize maturity date
    } 
    public CDAccount(
        // Checking Account Keyword args constructor
        Depositor depositor, // depositor
        Integer accountNumber, // account number
        Boolean accountStatus, // account Status
        Double accountBalance, // account balance
        Calendar maturityDate){
        super(
            // Savings account class constructor
            depositor, // depositor
            accountNumber, // accountnumber
            "CD", // account Type
            accountStatus, // accountStatus
            accountBalance // account balance
        );

        // CD Account Constructor with maturity date
        this.maturityDate = (Calendar) maturityDate.clone(); // set maturity date
        accountType = "CD"; // account type

        // compute CDterm
        Calendar today = Calendar.getInstance(); // time now
        if (today.before(maturityDate)){
            // if today before maturity date
            int yearDifference = maturityDate.get(Calendar.YEAR) - 
                                today.get(Calendar.YEAR); // year difference
            int monthDifference = maturityDate.get(Calendar.MONTH) -
                                today.get(Calendar.MONTH); // month difference
            int totalMonths = yearDifference * 12 + monthDifference; // total months
            CDTerm = totalMonths; // set CD term
        } else {
            CDTerm = 0; // Term expired
        }
    }
    public CDAccount(
        // Checking Account Keyword args constructor
        Depositor depositor, // depositor
        Integer accountNumber, // account number
        Boolean accountStatus, // account Status
        Double accountBalance, // account balance
        Integer CDTerm
    ){ // cd term
         super(
            // Savings account class constructor
            depositor, // depositor
            accountNumber, // accountnumber
            "CD", // account Type
            accountStatus, // accountStatus
            accountBalance // account balance
        );

        // CD Account constructor with CD term for new account
        maturityDate = Calendar.getInstance(); // initialize maturity date
        maturityDate.add(Calendar.MONTH, CDTerm); // compute maturity date
        accountType = "CD"; // account type
    }
    public CDAccount(CDAccount otherCDAccount){
        // CD account copy constructor
        super(otherCDAccount); // call super class copy constructor
        maturityDate = Calendar.getInstance(); // initialize new maturity date
        this.maturityDate = (Calendar) otherCDAccount.maturityDate.clone(); // copy maturity date
        this.CDTerm = otherCDAccount.CDTerm; // copy cd term
    }

    /* CD Account Getter methods */
    // Get maturity date method
    public Calendar getMaturityDate(){
        // returns a copy of the maturity date
        return (Calendar) maturityDate.clone();
    }
    // get term of CD method. return term of CD
    public Integer getCDTerm(){return CDTerm;}
    // private setter method

    // CD account Balance method
    public TransactionReceipt balance(TransactionTicket transactionTicket){
        // CD Class Balance method. Returns a transaction receipt with the balance
        // maturity date
        TransactionReceipt transactionReceipt = new TransactionReceipt(
            transactionTicket, // transaction ticket
            accountBalance, // account balance
            accountBalance, // account balance
            true, // success
            "",
            maturityDate // maturity date
        );
        // add transaction receipt
        addTransactionReceipt(transactionReceipt); // add receipt
        return transactionReceipt; // return receipt
    }

    // CD Account Overridden Methods
    public TransactionReceipt withdraw(TransactionTicket transactionTicket)
            throws InsufficientFundsException, InvalidAmountException {
        // CD Withdraw method. Permits a withdrawl after the maturity date
        // returns a transaction receipt if successful
        Calendar today = Calendar.getInstance(); // time now

        try {
            if (maturityDate.before(today)){
                // Compute new Maturity Date
                Calendar newMaturityDate = (Calendar) maturityDate.clone();
                newMaturityDate.add(Calendar.MONTH, transactionTicket.getCDTerm());
                maturityDate = newMaturityDate;

                // Perform Withdrawl
                TransactionReceipt transactionReceipt = super.withdraw(transactionTicket);
                // return CD recepit
                return new TransactionReceipt(
                    transactionTicket, // transaction ticket
                    transactionReceipt.getPreTransactionBalance(), // pre balance
                    transactionReceipt.getPostTransactionBalance(), // post balance
                    true, // success
                    "", // no reason
                    maturityDate // new maturity date
                );
            } else {
                 // Maturity date not reached
                throw new CDMaturityDateException(
                "Maturity date " + Utilities.printDate(maturityDate) + " not reached"
                );
            }
        } catch (CDMaturityDateException e) {
                // return transaction ticket
                return maturityDateFailure(transactionTicket, e);
        }
    }

    public TransactionReceipt deposit(TransactionTicket transactionTicket)
            throws InvalidAmountException {
        // Depositor can never make a deposit before CD a maturity date
        Calendar today = Calendar.getInstance(); // get todays date
        try {
            // try transaction
            if (today.after(maturityDate)){
                // Generate transaction
                TransactionReceipt transactionReceipt = super.deposit(transactionTicket); 
                // Compute new maturity date
                Calendar newMaturityDate = (Calendar)today.clone();
                newMaturityDate.add(Calendar.MONTH, transactionTicket.getCDTerm());
                maturityDate = newMaturityDate;
                return new TransactionReceipt(
                    transactionTicket, // transaction Ticket
                    transactionReceipt.getPreTransactionBalance(), // pre balance
                    transactionReceipt.getPostTransactionBalance(), // post transaction
                    true, // success
                    "",
                    maturityDate // new maturity date
                );
            } else {
                // throw maturtiy date exceptyon
                throw new CDMaturityDateException(
                    "Maturity date: " + Utilities.printDate(maturityDate) +
                    " not reached" // error message
                );
            }
        } catch (CDMaturityDateException e){
            return maturityDateFailure(transactionTicket, e);
        }
    }

    /* Receipt Generator */
    public TransactionReceipt maturityDateFailure(TransactionTicket transactionTicket,
                                                CDMaturityDateException e){
        TransactionReceipt transactionReceipt = new TransactionReceipt(
            transactionTicket, // transaction ticket
            accountBalance, // pre transaction balance
            accountBalance, // post transaction balance
            false, // transaction failed
            e.getMessage(), // error message
            maturityDate // maturity date
        );
        // add receipt
        addTransactionReceipt(transactionReceipt);
        return transactionReceipt; // return receipt
    }

    // To string method
    public String toString(){
        // CD Account Class to string method returns a formated string
        return super.toString() + 
                String.format("%15s", Utilities.printDate(maturityDate));
    }
}
