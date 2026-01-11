public class InvalidMenuSelectionException extends Exception {
        /*
            Invalid Menu Selection Exception class
            returns an exception if the user enters an invalid 
            menu option
        */
       public InvalidMenuSelectionException(String message){
            // Invalid menu selection exception constructor
            super(message); // exception super constructor
       }
}
