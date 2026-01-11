import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Calendar;

public class Utilities {
    /*
     * Utilities class
     * contains helpful methods for formating and generating 
     * null accounts. All methods are static and can be used across the package
     */
    public static String printDate(Calendar date){
        // Print date method. returns a formated string a calendar object
        int month = date.get(Calendar.MONTH) + 1; // get month
        int day = date.get(Calendar.DAY_OF_MONTH); // get day
        int year = date.get(Calendar.YEAR); // get year
        // Formated time stamp string
        String timeStamp = String.format("%02d/%02d/%04d",
                                            month, day, year);
        return timeStamp; // return time stamp
    }

    public static String printBalance(Double amount){
        // Print Balance method. return a formatted string of a balance
        return String.format("$%,.2f", amount);
    }

    // null name method
    public static Name nullName(){
        // returns a null name
        return new Name(" ", " "); // null name
    }

    // null depositor method
    public static Depositor nullDepositor(){
        // Null depositor method returns a null depositor
        Depositor nullDepositor = new Depositor(nullName(), " "); // null depositor
        return nullDepositor; // return null depositor
    }

    // Null account Method
    public static Account nullAccount(){
        // Null account Method returns a null account
        Account nullAccount = new Account(
            nullDepositor(), // null depositor
            000000, // account number
            " ",
            false, // account status
            0.0 // account balance
            );
        return nullAccount; // return null account
    }

    public static TransactionTicket nullTransactionTicket (Integer accountNumber){
        // Null transaction ticket method returns a null transaction ticket
        TransactionTicket nullTicket = new TransactionTicket(
            " ", // transaction type
            accountNumber, // account number
            " ", // account Type
            Calendar.getInstance(), // time
            0.0, // amount
            0 
        );
        return nullTicket;
    }

    public static TransactionTicket nullTransactionTicket (Check checkToClear){
        // Null transaction ticket method returns a null transaction ticket
        TransactionTicket nullTicket = new TransactionTicket(
            "Clear Check", // transaction type
            checkToClear.getAccountNumber(), // account number
            " ", // account Type
            Calendar.getInstance(), // time
            0.0, // amount
            0 
        );
        return nullTicket;
    }

    public static TransactionTicket nullTransactionTicket(TransactionTicket transactionTicket){
        // Null transaction ticket method returns a null transaction ticket
        TransactionTicket nullTicket = new TransactionTicket(
            transactionTicket.getTransactionType(), // transaction type
            transactionTicket.getAccountNumber(), // account number
            " ", // account Type
            Calendar.getInstance(), // time
            0.0, // amount 
            0
        );
        return nullTicket;
    }

    public static TransactionReceipt nullTransactionReceipt(TransactionTicket transactionTicket){
        TransactionReceipt transactionReceipt = new TransactionReceipt(
            transactionTicket, // transaction ticket
            0.0, // pre balance
            0.0, // post balance
            false, // failed
            "Null Transaction Receipt"
        );
        return transactionReceipt; // return transaction receipt
    }

    public static final int NAME_FIRST_LEN = 20;
    public static final int NAME_LAST_LEN = 20;
    public static final int SSN_LEN = 11;
    public static final int ACCT_TYPE_LEN = 12;
    public static final int TT_TYPE_LEN = 20;
    public static final int RECEIPT_REASON_LEN = 50;

    public static void writeFixedString(DataOutput out, String s, int length) throws IOException {
        if (s == null) s = "";
        int i = 0;
        for (; i < s.length() && i < length; i++) {
            out.writeChar(s.charAt(i));
        }
        for (; i < length; i++) {
            out.writeChar(' ');
        }
    }

    public static String readFixedString(DataInput in, int length) throws IOException {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(in.readChar());
        }
        return sb.toString();
    }
}
