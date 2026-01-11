public class CheckTooOldException extends Exception {
        /*
            Check too Old Exception
            Extend check. Throws an exception is the check
            is older than 6 months
        */
       public CheckTooOldException(String message){
            // Check too old exception
            super(message); // Exception class
       }
}
