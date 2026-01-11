import java.util.Calendar;

public class Check {
    /*
     * Check Class
     * contains an account number, the check amount, and date of check
     */
    private Integer accountNumber; // account number
    private Double checkAmount; // check amount
    private Calendar dateOfCheck; // date of check
    
    // Contsructor series
    public Check(){} // no args constructor
    public Check(Integer accountNumber, Double checkAmount, Calendar dateOfCheck){
        // Check class key work args constructor
        this.accountNumber = accountNumber; // set account number
        this.checkAmount = checkAmount; // set check amount
        this.dateOfCheck = dateOfCheck; // set date of check
    }
    public Check(Check otherCheck){
        // Check class copy constructor
        dateOfCheck = Calendar.getInstance(); // new calendar
        dateOfCheck = otherCheck.dateOfCheck; // copy date
        accountNumber = otherCheck.accountNumber; // copy account number
        checkAmount = otherCheck.checkAmount; // copy check amount
    }

    // Check class getter series
    public Integer getAccountNumber(){return accountNumber;} // get account number
    public Double getCheckAmount(){return checkAmount;} // get check amount
    public Calendar getDateOfCheck(){
        // Get date of check. returns copy of check date
        Calendar dateOfCheckCopy = Calendar.getInstance(); // new calendar
        dateOfCheckCopy = dateOfCheck; // copy check date
        return dateOfCheckCopy; // return copy
    }

    // Check clas methods
    public String toString(){
        // Overridden check class to string method
        return "Check Amount: " + Utilities.printBalance(checkAmount) +
                " - Date: " + Utilities.printDate(dateOfCheck);
    }
}
