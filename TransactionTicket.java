import java.io.*;
import java.util.Calendar; // import calendar

public class TransactionTicket {
     /*
     * Transaction Ticket Class
     */
    private String transactionType; // transaction type
    private Integer accountNumber; // account number
    private String accountType; // transaction type
    private Calendar transactionDate; // date of transaction date
    private Double transactionAmount; // amount of transaction
    private Integer newCDTerm; // new CD term

    // declar constants
    public static final int TYPE_LEN = Utilities.TT_TYPE_LEN;
    public static final int ACCTYPE_LEN = Utilities.ACCT_TYPE_LEN;
    public static final int RECORD_SIZE = 8 + TYPE_LEN * 2 + 8 + 4 + 4 + ACCTYPE_LEN * 2;



    public TransactionTicket(){} // transaction ticket no args constructor
    public TransactionTicket(
        // Transaction Ticket Constructor
        String transactionType, // transaction type
        Integer accountNumber, // account number
        String accountType, // account type
        Calendar transactionDate, // transaction date
        Double transactionAmount, // transaction amount
        Integer newCDTerm // new CD term
    ){
        // Transaction Ticket keyword args constructor
        this.transactionType = transactionType; // transaction type
        this.accountNumber = accountNumber; // account number
        this.accountType = accountType; // account type
        this.transactionDate = transactionDate; // transaction Date
        this.transactionAmount = transactionAmount; // transcation amount
        this.newCDTerm = newCDTerm; // set cd term
    }
    public TransactionTicket(TransactionTicket otherTransactionTicket){
        // Transaction Ticket copy constructor
        this.transactionType = otherTransactionTicket.transactionType; // copy transaction type
        this.accountNumber = otherTransactionTicket.accountNumber; // copy account number
        this.accountType = otherTransactionTicket.accountType; // account type
        this.transactionDate = (Calendar) otherTransactionTicket.transactionDate.clone(); // copy transaction date
        this.transactionAmount = otherTransactionTicket.transactionAmount; // copy transaction amount
    }

    // Transaction Ticket methods
    public Integer getAccountNumber(){return accountNumber;} // return account Number
    public String getAccountType(){return accountType;} // return account type
    public Calendar getTransactionDate(){return transactionDate;} // return transaction date
    public String getTransactionType(){return transactionType;} // return transaction type
    public Double getTransactionAmount(){return transactionAmount;} // return transaction amount
    public Integer getCDTerm() {return newCDTerm;} // return new CD term

    public void writeToRAF(RandomAccessFile raf) throws IOException {
        raf.writeLong(transactionDate != null ? transactionDate.getTimeInMillis() : 0L);
        Utilities.writeFixedString(raf, transactionType, TYPE_LEN);
        raf.writeDouble(transactionAmount);
        raf.writeInt(newCDTerm);
        raf.writeInt(accountNumber);
        Utilities.writeFixedString(raf, accountType, ACCTYPE_LEN);
    }

    public void readFromRAF(RandomAccessFile raf) throws IOException {
        long millis = raf.readLong();
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(millis);
        this.transactionDate = cal;
        this.transactionType = Utilities.readFixedString(raf, TYPE_LEN).trim();
        this.transactionAmount = raf.readDouble();
        this.newCDTerm = raf.readInt();
        this.accountNumber = raf.readInt();
        this.accountType = Utilities.readFixedString(raf, ACCTYPE_LEN).trim();
    }
}
