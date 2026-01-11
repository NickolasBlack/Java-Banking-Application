public class BalanceRemainingException extends Exception {
        /*
            Balance Remaining Exception class
            extends exception. Get returned when an account
            has a balance if it its closed or deleted
        */
       public BalanceRemainingException(String message){
            // Balance Remaining Exception Constructor
            super(message); // exception class constructor
       }
}
