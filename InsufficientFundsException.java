public class InsufficientFundsException extends Exception {
    /*
        Insufficient Funds Exception 
        extends exception class. returns an exception if an 
        account has insufficient funds
    */
   private Double priorAccountBalance; // prior 

   public InsufficientFundsException(){};
   public InsufficientFundsException(String message){
        // Insufficient funds exception constructor
        super(message); // exception class super constructor
   }
   public InsufficientFundsException(String message, Double priorAccountBalance){
        // Insufficient funds exception constructor with prior account Balance
        super(message); // call super
        this.priorAccountBalance = priorAccountBalance; // set prior account balance
   }

   // Prior account balance getter function
   public Double getPriorAccountBalance(){return priorAccountBalance;}
}
