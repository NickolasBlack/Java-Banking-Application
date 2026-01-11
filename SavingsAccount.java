public class SavingsAccount extends Account {
    /*
        Savings account Class
        Extends account. Depositor can make a deposit and withdrawl
        at any time
    */

    public SavingsAccount(){} // no args constructor
    public SavingsAccount(
        Depositor depositor, // depositor
        Integer accountNumber, // account number
        Boolean accountStatus, // account Status
        Double accountBalance // account balance
    ){
        // Savings account key word args constructor
        super(
            depositor, // set depositor
            accountNumber, // set account number
            "Savings", // set account type
            accountStatus, // set account status
            accountBalance // account balance
        );
    }
    public SavingsAccount(SavingsAccount otherSavingsAccount){
        // Savings account Copy constructor
        super(otherSavingsAccount); // copy account
    }

    /* Savings Account Overriden methods */
    // Savings account Withdraw
    public TransactionReceipt withdraw(TransactionTicket transactionTicket)
            throws InsufficientFundsException, InvalidAmountException {
        // Savings Account class Withdraw. performs a withdrawl on a savings account
        return super.withdraw(transactionTicket); // Super withdraw
    }

    // Savings Account Deposit
    public TransactionReceipt deposit(TransactionTicket transactionTicket)
            throws InvalidAmountException{
        // Transaction receipt Deposit method. Performs a deposit of a
        // savings account
        return super.deposit(transactionTicket); // Super class 
    }
}
