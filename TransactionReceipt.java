import java.io.*;
import java.util.Calendar; // import calendar

public class TransactionReceipt  {
    /*
     * Transaction Receipt class
        contains a transaction ticket, pre transaction balance,
        post transaction balacne, transaction success, reason 
        for failure, and maturity date for CD transactions
     */
    private TransactionTicket transactionTicket; // transaction ticket
    private Double preTransactionBalance; // pre transaction balance
    private Double postTransactionBalance; // post transaction balance
    private Boolean transactionSuccess; // transaction success
    private String reasonForFailure; // reason for failure
    private Calendar maturityDate; // maturity date for CD accounts

   public static final int RECORD_SIZE =
            TransactionTicket.RECORD_SIZE + 1 + Utilities.RECEIPT_REASON_LEN * 2 + 8 + 8;


    public TransactionReceipt(){}
    public TransactionReceipt(
        TransactionTicket transactionTicket, // transaction ticket
        Double preTransactionBalance, // pre transaction balance
        Double postTransactionBalance, // post transation balance
        Boolean transactionSuccess, // transaction success
        String reasonForFailure // reason for falure
    ){
        // Set transaction ticket variables
        this.transactionTicket = new TransactionTicket(transactionTicket); // initialize and copy
        this.preTransactionBalance = preTransactionBalance; // set transaction balance
        this.postTransactionBalance = postTransactionBalance; // set post transaction balance
        this.transactionSuccess = transactionSuccess; // set transaction success
        this.reasonForFailure = reasonForFailure; // set reason for failure
    }
    public TransactionReceipt(TransactionReceipt otherTransactionReceipt){
        // Transaction receipt copy constructror
        this.transactionTicket = new TransactionTicket(otherTransactionReceipt.transactionTicket); // initialize and copy
        this.preTransactionBalance = otherTransactionReceipt.preTransactionBalance; // set transaction balance
        this.postTransactionBalance = otherTransactionReceipt.postTransactionBalance; // set post transaction balance
        this.transactionSuccess = otherTransactionReceipt.transactionSuccess; // set transaction success
        this.reasonForFailure = otherTransactionReceipt.reasonForFailure; // set reason for failure
    }
    public TransactionReceipt(
        TransactionTicket transactionTicket, // transaction ticket
        Double preTransactionBalance, // pre transaction balance
        Double postTransactionBalance, // post transation balance
        Boolean transactionSuccess, // transaction success
        String reasonForFailure, // reason for falure
        Calendar newMaturityDate // new maturity date
    ){
        // Transaction receipt constructor for CD account Transactions
        this.transactionTicket = transactionTicket; // transaction ticket
        this.preTransactionBalance = preTransactionBalance; // pre transaction balance
        this.postTransactionBalance = postTransactionBalance; // post transaction balance
        this.transactionSuccess = transactionSuccess; // transaction success
        this.reasonForFailure = reasonForFailure;// reason for failue
        this.maturityDate = newMaturityDate; // set new maturity date
    }

    // Transaction Receipt overridden abstract methods
    public TransactionTicket getTransactionTicket(){return transactionTicket;} // return ticket
    public Boolean getTransactionSuccess(){return transactionSuccess;} // return transaction success
    public Double getPreTransactionBalance(){return preTransactionBalance;} // return pre balance
    public Double getPostTransactionBalance(){return postTransactionBalance;} // return post balance
    public String getReasonForFailure(){return reasonForFailure;} // return reason for failure
    public Calendar getMaturityDate(){return (Calendar)maturityDate.clone();} // return maturity date
    
    /*
     * Transaction Receipt subclass methods
     */

     // Transaction Receipt print success method
    public String printSuccess(){
        // Transaction receipt print success method. Returns done or failed
        if(transactionSuccess){
            return "Done"; // return done
        } else {
            return "Failed"; // return failed
        }
    }

    // Transaction Receipt toString methods
    public String printReceipt(String clientName){
        // Transaction receipt to string. prints the boiler plate headline
        // for a transaction receipt
        String message = "Transaction Requested: " + 
            transactionTicket.getTransactionType() + // tranaction type
            "\nClient Name: " + clientName + // client name
            "\t\tAccount Number: " + // account number
            Integer.toString(transactionTicket.getAccountNumber()) +
            "\nAccount Type: " + transactionTicket.getAccountType();
            if(transactionTicket.getAccountType().equals("CD")
            && maturityDate != null){
                message += "\t\t\tMaturity Date: " + Utilities.printDate(maturityDate); // print maturity date
            }
        // return string
        return message;
    }

    public String toString(){
        // Transaction Reciept overridden to string method returns a string
        String  message = String.format("%-10s %-20s $%,14.2f %10s %10s %25s%n",
                Utilities.printDate(transactionTicket.getTransactionDate()), // Ticket time
                transactionTicket.getTransactionType(), // type of transaction
                transactionTicket.getTransactionAmount(), // transaction amount
                printSuccess(), // transaction status
                Utilities.printBalance(postTransactionBalance), // post balance
                reasonForFailure); // reason for failure
        return message; // return message
    }

    public void writeToRAF(RandomAccessFile raf) throws IOException {
        transactionTicket.writeToRAF(raf);
        raf.writeBoolean(transactionSuccess);
        Utilities.writeFixedString(raf, reasonForFailure, Utilities.RECEIPT_REASON_LEN);
        raf.writeDouble(preTransactionBalance);
        raf.writeDouble(postTransactionBalance);
    }

    public void readFromRAF(RandomAccessFile raf) throws IOException {
        TransactionTicket tt = new TransactionTicket();
        tt.readFromRAF(raf);
        this.transactionTicket = tt;
        this.transactionSuccess = raf.readBoolean();
        this.reasonForFailure = Utilities.readFixedString(raf, Utilities.RECEIPT_REASON_LEN).trim();
        this.preTransactionBalance = raf.readDouble();
        this.postTransactionBalance = raf.readDouble();
    }

}
