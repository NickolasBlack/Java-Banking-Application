public class AccountOpenException extends Exception {
    /*
        Account Open Exception Class
        extend exception. Returns an exception if 
        an account is open and gets re-opened
    */
   public AccountOpenException(String message){
        // Account open exception class constructor
        super(message); // Exception class constructor
   }
}
