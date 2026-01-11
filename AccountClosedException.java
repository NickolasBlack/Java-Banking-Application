public class AccountClosedException extends Exception {
    /*
        Account Closed Exception Class
        extends exception. returns an exception if an account
        that is already closed tries to get closed again
    */
   public AccountClosedException(String message){
        // Account Closed Exception Class 
        super(message); // call super constructor
   }
}
