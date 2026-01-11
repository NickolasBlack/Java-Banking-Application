import java.io.*;
import java.io.RandomAccessFile;

public class Name {
    /*
     * Name class
        contains the first and last name of a depositor
     */
    private String firstName; // first name
    private String lastName; // lastName
    
    public static final int FIRST_LEN = Utilities.NAME_FIRST_LEN;
    public static final int LAST_LEN = Utilities.NAME_LAST_LEN;
    public static final int RECORD_SIZE = (FIRST_LEN + LAST_LEN) * 2;


    public Name (){}
    public Name(String firstName, String lastName){
        // Name key word args constructor'
        this.firstName = firstName; // set first Name
        this.lastName = lastName; // set last name
    }
    public Name(Name otherName){
        // Name copuy constructor
        this.firstName = otherName.firstName; // set first name
        this.lastName = otherName.lastName; // last name
    }

    // Get First name method. Returns the depositors first name
    public String getFirstName(){return firstName;}
    // Get Last name method. Returns the depositors last name
    public String getLastName(){return lastName;}

    // Name subclass methods
    public String toString(){
        // Overloaded to to string method. returns a formated string
        return firstName + " " + lastName; // return {firstName} {lastName}
    }

    public Boolean equals(Name otherName){
        // overloaded equals method. Compares the string of two names
        if(this.toString().equals(otherName.toString())){
            return true; //return true
        } else {
            return false; // return false
        }
    }

    public void writeToRAF(RandomAccessFile raf) throws IOException {
        Utilities.writeFixedString(raf, firstName, FIRST_LEN);
        Utilities.writeFixedString(raf, lastName, LAST_LEN);
    }

    public void readFromRAF(RandomAccessFile raf) throws IOException {
        this.firstName = Utilities.readFixedString(raf, FIRST_LEN).trim();
        this.lastName = Utilities.readFixedString(raf, LAST_LEN).trim();
    }
}

