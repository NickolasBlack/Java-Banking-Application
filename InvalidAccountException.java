public class InvalidAccountException extends Exception{
    /*
    Invalid Account Exception Class extends exception
    returns an execeptiom if an a transaction is performed on an invalid account
     */
    public InvalidAccountException(String message){
        // Invalid Account Exception Consructor
        super(message); // call Exception class super constructor
    }
}
