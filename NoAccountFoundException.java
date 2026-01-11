public class NoAccountFoundException extends Exception {
        /*
            No Account Found Exception Class
            extends exception. Gets returned when an account
            is not found in the database
        */
       public NoAccountFoundException(String message){
            // No Account found exception constructor
            super(message); // exception class constructor
       }
}
