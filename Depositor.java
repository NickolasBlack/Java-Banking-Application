import java.io.*;
import java.io.RandomAccessFile;

public class Depositor {
    /*
     * Depositor Class
        // Contains a depositor name and ssn
     */
    private Name depositorName; // depositor name
    private String socialSecurityNumber; // ssn

    public static final int RECORD_SIZE = Name.RECORD_SIZE + Utilities.SSN_LEN * 2;


    //private static final long serialVersionUID = 1003L;

    // Depositor constructor
    public Depositor(){} // No args constructor
    public Depositor(Name depositorName, String socialSecurityNumber){
        this.depositorName = depositorName; // set client object
        this.socialSecurityNumber = socialSecurityNumber; // set ssn string
    }
    public Depositor(Depositor otherDepositor){
        this.depositorName = new Name(otherDepositor.depositorName); // copy name
        this.socialSecurityNumber = otherDepositor.socialSecurityNumber; // copy social security number
    }

    // Depositor overridden methods
    public Name getName(){return new Name(depositorName);} // GetName Method returns name
    public String getSSN(){return socialSecurityNumber;} // Get SSN method returns ssn

    // Depositor subclass methods
    public String toString(){
        // Depositor overloaded string method returns a formatted string
        return "Client: " + depositorName.toString() + 
                "\t\tSSN: " + socialSecurityNumber; // return {Name}___{SSN}
    }

    public Boolean equals(Depositor otherDepositor){
        // Depositor equals method. Confirms to depositors are equal
        if(depositorName.equals(otherDepositor.depositorName) && 
        socialSecurityNumber.equals(otherDepositor.socialSecurityNumber)){
            return true; // return true
        } else {
            return false; // return false
        }
    }

   public void writeToRAF(RandomAccessFile raf) throws IOException {
        depositorName.writeToRAF(raf);
        Utilities.writeFixedString(raf, socialSecurityNumber, Utilities.SSN_LEN);
    }

    public void readFromRAF(RandomAccessFile raf) throws IOException {
        Name n = new Name();
        n.readFromRAF(raf);
        this.depositorName = n;
        this.socialSecurityNumber = Utilities.readFixedString(raf, Utilities.SSN_LEN).trim();
    }

}
