public class CDMaturityDateException extends Exception {
        /*
            CD Maturity Date Exception Class 
            extend exception. returns an exception if the 
            CD maturity date has not passed
        */
       public CDMaturityDateException(String message){
            // CD Maturity dtae Exception class constuctor
            super(message); // Excception class constructor
       }
}
