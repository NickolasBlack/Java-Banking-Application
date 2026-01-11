
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Calendar;

public class Bank {
     /*
     * Bank Class
     * contains static variables total number of accounts, checking accounts
     * savings accounts, CD accounts, total account balance, checking balance, 
     * savings balance, cd balance, and array of accounts
     * 
     * NOTE: Arraylist of accounts not genAccounts, because bank only stores accounts
     * and there is no planned extention (ie: Investment account or 401k) of 
     * gen account aside to account
     */

    private ArrayList<Account> BankAccounts; // Bank Accounts

    // Static member variables
    static private Integer totalAccounts = 0; // total number of accounts
    static private Integer totalSavingsAccounts = 0; // total number of savings accounts
    static private Integer totalCheckingAccounts = 0; // total number of checking accounts
    static private Integer totalCDAccounts = 0; // total number of CD Accounts
    static private Double totalBalance = 0.0; // total balance
    static private Double checkingBalance = 0.0; // checking balance
    static private Double savingsBalance = 0.0; // savings balance
    static private Double cdBalance = 0.0; // CD balance

    private static final String ACCOUNTS_FILENAME = "BankAccounts.dat";


    // Bank Class Constructor
    public Bank(){
        BankAccounts = new ArrayList<Account>();
    }
    public Bank(ArrayList<Account> BankAccounts){
        // Bank Key Word args constructor
        this.BankAccounts = BankAccounts; // Copy Bank Account array
        // compute Static variables
        for(int index = 0; index < BankAccounts.size(); index++){
            // Copy account
            Account tempAccount = BankAccounts.get(index);
            // Count account and balance
            addAccount(); // increment total
            addTotal(tempAccount.accountBalance); // increment balance
            // check account type
            switch(tempAccount.accountType){
                case "Checking":
                    addCheckingAccount(); // add checking account
                    addCheckingBalance(tempAccount.accountBalance); // account balance
                    break;
                case "Savings":
                    addSavingsAccount(); // add savings account
                    addSavingsBalance(tempAccount.accountBalance); // savings balance
                    break;
                case "CD":
                    addCDAccount(); // CD account
                    addCDBalance(tempAccount.accountBalance); // account balance;
            }
        }
    }
    public Bank(Bank bank){
        // Bank copy constructor
        BankAccounts = new ArrayList<>();
        for (Account acct : bank.BankAccounts){
           addBankAccount(new Account(acct)); // add account
        }
    }

    /*
     * Bank Class Static methods
     */

    // Bank Class Total Account incrementors
    public void addAccount(){totalAccounts++;} // increment account number
    public void addSavingsAccount(){totalSavingsAccounts++;} // add savings account
    public void addCheckingAccount(){totalCheckingAccounts++;} // add checking account
    public void addCDAccount(){totalCDAccounts++;} // add CD account
    // Bank Class Account total balance incrementors
    public void addTotal(Double amount){totalBalance += amount;} // increment total balance
    public void addCheckingBalance(Double amount){checkingBalance += amount;} // increment checking
    public void addSavingsBalance(Double amount){savingsBalance += amount;} // increment savings
    public void addCDBalance(Double amount){cdBalance += amount;} // increment cd balance
    // Bank Class Total Account decrementors
    public void removeAccount(){totalAccounts--;} // decrement total accounts
    public void removeSavingsAccount(){totalSavingsAccounts--;} // decrement total savings
    public void removeCheckingAccount(){totalCheckingAccounts--;} // decrement total checking
    public void removeCDAccount(){totalCDAccounts--;} // decrement CD accounts total
    // Bank Class Total Account Balance decrementors
    public void subtractTotal(Double amount){totalBalance -= amount;} // subtract from total
    public void subtractCheckingBalance(Double amount){checkingBalance -= amount;} // subtract checking
    public void subtractSavingsBalance(Double amount){savingsBalance -= amount;} // subtract savings
    public void subtractCDBalance(Double amount){cdBalance -= amount;} // subtract cd
    // Bank Class Total Account Getters
    public Integer getTotalAccounts(){return totalAccounts;} // get total accounts
    public Integer getTotalSavingsAccounts(){return totalSavingsAccounts;} // get total savings
    public Integer getTotalCheckingAccounts(){return totalCheckingAccounts;} // get total checking
    public Integer getTotalCDAccounts(){return totalCDAccounts;} // get CD total
    // Bank Class Total Account Balances Getters
    public Double getTotalBalance(){return totalBalance;} // get total balance
    public Double getSavingsBalance(){return savingsBalance;} // get total savings balance
    public Double getCheckingBalance(){return checkingBalance;} // return checking balance
    public Double getCDBalance(){return cdBalance;} // return CD balance

    // Bank class add account to balance
    public void addAccountBalance(TransactionTicket transactionTicket){
        // Add to total
        addTotal(transactionTicket.getTransactionAmount()); // add total
        switch(transactionTicket.getAccountType()){
            case "Checking":
                addCheckingBalance(transactionTicket.getTransactionAmount()); // account balance
                break;
            case "Savings":
                addSavingsBalance(transactionTicket.getTransactionAmount()); // savings balance
                break;
            case "CD":
                addCDBalance(transactionTicket.getTransactionAmount()); // account balance;
                break;
        }
    }

     // Bank class add account to balance
    public void subtractAccountBalance(TransactionTicket transactionTicket){
        // subtract total
        subtractTotal(transactionTicket.getTransactionAmount()); // subtract total
        switch(transactionTicket.getAccountType()){
            case "Checking":
                subtractCheckingBalance(transactionTicket.getTransactionAmount()); // account balance
                break;
            case "Savings":
                subtractSavingsBalance(transactionTicket.getTransactionAmount()); // savings balance
                break;
            case "CD":
                subtractCDBalance(transactionTicket.getTransactionAmount()); // account balance;
                break;
        }
    }

    public void addAccountTotal(TransactionTicket transactionTicket){
        addAccount(); // add account
         switch(transactionTicket.getAccountType()){
            case "Checking":
                addCheckingAccount();; // account balance
                break;
            case "Savings":
                addSavingsAccount();; // savings balance
                break;
            case "CD":
                addCDAccount(); // account balance;
                break;
        }
    }

    public void subtractAccountTotal(TransactionTicket transactionTicket){
        removeAccount(); // subtracts qccount
         switch(transactionTicket.getAccountType()){
            case "Checking":
                removeCheckingAccount();; // account balance
                break;
            case "Savings":
                removeSavingsAccount();; // savings balance
                break;
            case "CD":
                removeCDAccount(); // account balance;
                break;
        }
    }

    /*
      * Bank Class Helper methods
      */
    
    // get Bank Accounts Method
    public ArrayList<Account> getBankAccounts(){
        // get bank Account method. returns a copy of the database
        return new ArrayList<>(BankAccounts); 
    }

    // find account index
    private Integer getAccountIndex(Integer accountNumber){
        // Finds the index of an account. returns -1 if account not found
        for (int index = 0; index < BankAccounts.size(); index++){
            // Loop through accounts and return index
            if(BankAccounts.get(index).getAccountNumber().equals(accountNumber)){
                return index; // return index
            }
        }
        return -1; // return -1 if account not found
    }

    // get account 
    public Account getAccount(Integer accountNumber){
        // finds an account and return a copy using the account number
        int accountIndex = getAccountIndex(accountNumber); // get index
        if (accountIndex != -1){
            // If the account exists
            return new Account(BankAccounts.get(accountIndex)); // return cop of account
        }
        return Utilities.nullAccount(); // return null account
    }

    // find depositor accounts
    public ArrayList<Account> findDepositorAccounts(String ssn, String transactionType){
        // Find depositor Accounts. returns an array list of all depositor accounts
        ArrayList<Account> depositorAccounts = new ArrayList<Account>();
        // initialize transaction ticket
        TransactionTicket transactionTicket = new TransactionTicket();

        // Loop through accounts 
        for (int index = 0; index < BankAccounts.size(); index++){
            if(BankAccounts.get(index).getDepositor().getSSN().equals(ssn)){
                // get account
                Account tempAccount = BankAccounts.get(index);

                // check the transaction type
                switch(transactionType){
                    case "Account Info":
                        // Generate transaction ticket
                        transactionTicket = new TransactionTicket(
                            transactionType, // account info
                            tempAccount.getAccountNumber(), // account number
                            tempAccount.getAccountType(), // account type
                            Calendar.getInstance(), // time now
                            0.0, // no transaction amount
                            0
                        );
                        break;
                    case "Account Info History":
                        // Generate transaction Ticket
                        transactionTicket = new TransactionTicket(
                            transactionType, // account info with history
                            tempAccount.getAccountNumber(), // account number
                            tempAccount.getAccountType(), // account type
                            Calendar.getInstance(), // time now
                            0.0, // no amount
                            0 // no cd term
                        );
                }

                // Generate transaction receipt and add
                TransactionReceipt transactionReceipt = new TransactionReceipt(
                    transactionTicket, // transaction ticket
                    tempAccount.getAccountBalance(), // account balance
                    tempAccount.getAccountBalance(), // post balance
                    true, // transaction successful
                    " "
                );

                // add transaction receipt
                tempAccount.addTransactionReceipt(transactionReceipt);
                // if account equals depositor ssn
                depositorAccounts.add(BankAccounts.get(index));
            }
        }
        // if no accounts found
        if (depositorAccounts.size() == 0){
            Account nullAccount = Utilities.nullAccount(); // get null acount
            depositorAccounts.add(nullAccount); // add null account
            return depositorAccounts; // return empty list
        } else {
            // Accounts found
            return depositorAccounts; // return accounts
        }
    }

    // Bank Class get Depositor name 
    public String getDepositorName(Integer accountNumber){
        // Returns the name of a depositor using their account number
        int accountIndex = getAccountIndex(accountNumber);

        // if account found
        if (accountIndex != -1){
            // return depositor name
            return BankAccounts.get( 
            getAccountIndex(accountNumber) // get index
            ).getDepositor().getName().toString();
        }

        // return null name
        return Utilities.nullName().toString();
    }

     /*
     * Transaction receipt generator series
     */

    // No account found receipt
    public TransactionReceipt noAccountReceipt(TransactionTicket transactionTicket,
                                                NoAccountFoundException e){
        // Bank No account receipt. returns a receipt if for no account found
        int accountIndex = getAccountIndex(transactionTicket.getAccountNumber());
        if (accountIndex == -1){
            // Iff account not found
            return new TransactionReceipt(
                transactionTicket, // transaction ticket
                0.0, // pre balance
                0.0, // post transaction balance
                false, // transaction failed
                e.getMessage() // error message
            );
        } else {
            // if account found
            return new TransactionReceipt(
                transactionTicket, // transaction ticket
                getAccount(transactionTicket.getAccountNumber()).accountBalance, // pre account balance
                getAccount(transactionTicket.getAccountNumber()).accountBalance, // post account balance
                false, // transaction successful
                e.getMessage() // error message
            ); // return No account receipt
        }
    }
    // Account Created receipt
    public TransactionReceipt accountCreated(Integer accountNumber, Double accountBalance,
                                            String accountType){
        // Bank class account created receipt generator. Creates a receipt that an 
        // account was created
        // Generate transaction Ticket
        TransactionTicket transactionTicket = new TransactionTicket(
            "Open New Account", // opne new account
            accountNumber, // account number
            accountType, // account type
            Calendar.getInstance(), // time of creation
            accountBalance,
            0
        );
        // return tranaction receipt
        return new TransactionReceipt(
            transactionTicket,
            accountBalance, // account balance
            accountBalance, // account balance
            true, // success 
            ""
        );
    }

    // Status failure
    public TransactionReceipt statusFailure(TransactionTicket transactionTicket,
                                            Exception e){
        // Get account
        Account accountCopy = getAccount(transactionTicket.getAccountNumber());
        int accountIndex;
        // return a Transaction Failure due to account status.
        TransactionReceipt transactionReceipt = new TransactionReceipt(); // new receipt
        switch(transactionTicket.getTransactionType()){
            case "Close Account":
                if (accountCopy.getAccountStatus() == false)
                // Account already closed
                transactionReceipt = new TransactionReceipt(
                    transactionTicket, // tranaction ticket
                    accountCopy.getAccountBalance(), // pre balance
                    accountCopy.getAccountBalance(), // post transaction
                    false, // transation failed
                    e.getMessage()
                );
                // Add receipt to account and add receipt
                accountIndex = getAccountIndex(transactionTicket.getAccountNumber());
                BankAccounts.get(accountIndex).addTransactionReceipt(transactionReceipt);
                return transactionReceipt; // return receipt
            case "Re-Open Account":
                if (accountCopy.getAccountStatus() == true)
                // account Already Open
                transactionReceipt = new TransactionReceipt(
                    transactionTicket, // transaction ticket
                    accountCopy.getAccountBalance(), // pre balance
                    accountCopy.getAccountBalance(), // post balance
                    false, // transaction failed
                    e.getMessage()
                );
                // Add receipt to account and add receipt
                accountIndex = getAccountIndex(transactionTicket.getAccountNumber());
                BankAccounts.get(accountIndex).addTransactionReceipt(transactionReceipt);
                return transactionReceipt; // return receipt
            default:
                return transactionReceipt;
        }
    }
    

    public TransactionReceipt balanceFailure(TransactionTicket transactionTicket,
                                            BalanceRemainingException e){
        // Bank Balance failure. returns a transaction recipt for balance issues
        // such as closing and deleting an account
        Double accountBalance = BankAccounts.get(
            getAccountIndex(transactionTicket.getAccountNumber())
        ).getAccountBalance();

        // Generate transaction receipt
        TransactionReceipt transactionReceipt = new TransactionReceipt(
            transactionTicket, // transaction ticket
            accountBalance, // pre balance
            accountBalance, // post balance
            false, // transaction failed
            e.getMessage() // exception message
        );

        // add receipt to account
        BankAccounts.get(
            getAccountIndex(transactionTicket.getAccountNumber())
        ).addTransactionReceipt(transactionReceipt);

        // Return receipt
        return transactionReceipt;
    }

    public TransactionReceipt transactionFailure( TransactionTicket transactionTicket,
                                                Exception e){
        // get account data
        Account accountCopy = getAccount(transactionTicket.getAccountNumber());
        // generate receipt
        TransactionReceipt transactionReceipt = new TransactionReceipt(
            transactionTicket, // traqnsaction ticket
            accountCopy.getAccountBalance(), // pre balance
            accountCopy.getAccountBalance(), // post balance
            false, // failed
            e.getMessage() // error message
        );
        // add receipt
        BankAccounts.get(
            getAccountIndex(accountCopy.getAccountNumber())
        ).addTransactionReceipt(transactionReceipt);
        return transactionReceipt; // return receipt
    }
    

     /*
     * Bank Class Transactional Series
     */

    // Add Account Method
    public void addBankAccount(Account bankAccount){
        // Add Bank Account method. appends bank account to database
        if (bankAccount != null){ // Safety check
            bankAccount.addTransactionReceipt(
                // Add transaction receipt for adding a new account
                accountCreated(
                    bankAccount.getAccountNumber(), // account number
                    bankAccount.getAccountBalance(), // account balance
                    bankAccount.getAccountType() // account type
                )
            );
            BankAccounts.add(bankAccount); // add account
            // adjust static variables
            addAccount(); // add account
            addTotal(bankAccount.getAccountBalance()); // add account balance
             // check account type
            switch(bankAccount.accountType){
                case "Checking":
                    addCheckingAccount(); // add checking account
                    addCheckingBalance(bankAccount.accountBalance); // account balance
                    break;
                case "Savings":
                    addSavingsAccount(); // add savings account
                    addSavingsBalance(bankAccount.accountBalance); // savings balance
                    break;
                case "CD":
                    addCDAccount(); // CD account
                    addCDBalance(bankAccount.accountBalance); // account balance;
            }
        }
    }

    // Bank Class get balance method
    public TransactionReceipt getBalance(TransactionTicket transactionTicket){
        // Bank get balance method returns the balance of an account
        int accountIndex = getAccountIndex(transactionTicket.getAccountNumber());
        try {
            if (accountIndex == -1){
                throw new NoAccountFoundException(
                    "Account Number: " + transactionTicket.getAccountNumber() +
                    " does not exist"
                );
            } else {
                return BankAccounts.get(accountIndex).balance(transactionTicket);
            }
        } catch (NoAccountFoundException e) {
            return noAccountReceipt(transactionTicket, e);
        }
    }

    // Bank Class Make deposit method
    public TransactionReceipt makeDeposit(TransactionTicket transactionTicket){
        // Bank class Make deposit method. Makes a deposit into an account.
        // returns a transaction Receipt
        int accountIndex = getAccountIndex(transactionTicket.getAccountNumber());
        try {
            if (accountIndex == -1){
                throw new NoAccountFoundException(
                    "Account Number : " + transactionTicket.getAccountNumber() +
                    " does not exist"
                );
            } else {
                return BankAccounts.get(accountIndex).deposit(transactionTicket);
            }
        } catch (NoAccountFoundException e){
            // return no account found
            return noAccountReceipt(transactionTicket, e);
        } catch (InvalidAmountException e) {
            return transactionFailure(transactionTicket, e);
        }
    }

    // Bank Class Make Withdrawl method
    public TransactionReceipt makeWithdrawl(TransactionTicket transactionTicket) {
        // Bank class Make Withdrawl method. Makes a withdrawl into an account.
        // returns a transaction Receipt
        int accountIndex = getAccountIndex(transactionTicket.getAccountNumber());
        try {
            if (accountIndex == -1){
                // throw no account found exception
                throw new NoAccountFoundException(
                    "Account Number: " + transactionTicket.getAccountNumber() +
                    " does not exist"
                );
            } else {
                // perform valid withdrawl
                return BankAccounts.get(accountIndex).withdraw(transactionTicket);
            }
        } catch (NoAccountFoundException e) {
            // return no account found error
            return noAccountReceipt(transactionTicket, e);
        } catch (InsufficientFundsException e) {
            // return insufficient funds receipt
            return transactionFailure(transactionTicket, e);
        } catch (InvalidAmountException e) {
            // Invalid amount exception
            return transactionFailure(transactionTicket, e);
        }
    }

    // Bank Class Clear Check method
    public TransactionReceipt clearCheck(Check checkToClear){
        // Bank class clear check method. clears a check and withdrawl from account.
        // returns a transaction Receipt
        int accountIndex = getAccountIndex(checkToClear.getAccountNumber());
        Account accountCopy = getAccount(accountIndex);
        // create transaction ticket
        TransactionTicket transactionTicket = new TransactionTicket(
            "Clear Check", // transaction type
            checkToClear.getAccountNumber(), // account number
            accountCopy.getAccountType(), // no account type
            Calendar.getInstance(), // time now
            checkToClear.getCheckAmount(), // transaction amount
            0 // no cd term
        );

        try {
            if (accountIndex == -1){
                throw new NoAccountFoundException(
                    "Account Number: " + checkToClear.getAccountNumber() +
                    " does not exist"
                );
            } else {
                // Create transaction receiptr
                TransactionReceipt transactionReceipt = BankAccounts.get(accountIndex)
                                                                    .clearCheck(checkToClear);
                subtractCheckingBalance(checkToClear.getCheckAmount()); // subtract checking
                subtractTotal(checkToClear.getCheckAmount()); // subtract from total
                return transactionReceipt; // return receipt
            }
        } catch (NoAccountFoundException e){
            return noAccountReceipt(transactionTicket, e); // new transaction ticket and error
        } catch (InvalidAmountException e ){
            return transactionFailure(transactionTicket, e);  
        } catch (PostDatedCheckException e) {
                return transactionFailure(transactionTicket, e);
        } catch (CheckTooOldException e) {
                return transactionFailure(transactionTicket, e);
        } catch (InsufficientFundsException e) {
                return transactionFailure(transactionTicket, e);
        } catch (InvalidAccountException e) {
                return transactionFailure(transactionTicket, e);
        }
    }

    // Bank Class Open Account Method
    public TransactionReceipt reOpenAccount(TransactionTicket transactionTicket){
        // Bank Class re open account method. Sets an account status to open 
        // and returns a transaction receipt
        int accountIndex = getAccountIndex(transactionTicket.getAccountNumber());
        try {
            if (accountIndex == -1){
                throw new NoAccountFoundException(
                    "Account Number: " + transactionTicket.getAccountNumber() +
                    " does not exist"
                );
            } else {
                // try transaction
                TransactionReceipt transactionReceipt = BankAccounts.get(accountIndex)
                                                        .openAccount(transactionTicket);
                return transactionReceipt; // return receipt
            }
        } catch (NoAccountFoundException e) {
            // return no account receipt
            return noAccountReceipt(transactionTicket, e);
        } catch (AccountOpenException e) {
            // return status failure receipt
            return statusFailure(transactionTicket, e);
        }
    }

    // Bank Class Close Account Method
    public TransactionReceipt closeAccount(TransactionTicket transactionTicket){
        // Bank Class close account method. Sets an account status to close
        // and return a transaction receipt
        int accountIndex = getAccountIndex(transactionTicket.getAccountNumber());
        try {
            if (accountIndex == -1){
                throw new NoAccountFoundException(
                    "Account Number: " + transactionTicket.getAccountNumber() +
                    " does not exist"
                );
            } else {
                // try transaction
                TransactionReceipt transactionReceipt = BankAccounts.get(accountIndex)
                                                                .closeAccount(transactionTicket);
                return transactionReceipt; // return receipt
            }
        } catch (AccountClosedException e) {
            // catch account already closed exception
            return statusFailure(transactionTicket, e);
        } catch (BalanceRemainingException e) {
            // catch balance remaining exception
            return balanceFailure(transactionTicket, e);
        } catch (NoAccountFoundException e) {
            // return no account found receipt
            return noAccountReceipt(transactionTicket, e);
        }
    }

    // Bank Class Delete Account Method
    public TransactionReceipt deleteAccount(TransactionTicket transactionTicket){
        // Bank class delete account method. deletes and account from the database
        // and returns a transaction receipt
        int accountIndex = getAccountIndex(transactionTicket.getAccountNumber());
        try {
            if (accountIndex == -1) {
                throw new NoAccountFoundException(
                    "Account Number: " + transactionTicket.getAccountNumber() +
                    " does not exist"
                );
            } else {
                // Attempt delete
                TransactionReceipt transactionReceipt = BankAccounts.get(accountIndex)
                                                        .deleteAccount(transactionTicket);
                 // remove account
                BankAccounts.remove(accountIndex);
                return transactionReceipt; // return receipt
            }
        } catch (NoAccountFoundException e) {
            return noAccountReceipt(transactionTicket, e);
        } catch (BalanceRemainingException e) {
            return balanceFailure(transactionTicket, e);
        }
    }

    // Account Info method
    public String accountInfo(String socialSecurityNumber){
        // returns a database of client accounts
        // social security number = ssn
        String transactiontype = "Account Info";
        // get accounts
        ArrayList<Account> depositorAccounts = findDepositorAccounts(
                                                socialSecurityNumber, transactiontype);

        // generate message
        String depositorInfo = "*".repeat(100) + // formatting
                                "\nTransaction Requested: " + transactiontype;

        if(depositorAccounts.get(0).getDepositor().getName().getFirstName().equals(" ")){
            depositorInfo += "\n\nNo Accounts found for SSN: " + socialSecurityNumber + "\n";
            return depositorInfo; // return string if no accounts found
        }
        // print boiler plate headline
        depositorInfo += "\n" + depositorAccounts.get(0).getDepositor().toString() +
                                "\n\n" + String.format("%-20s %-12s %-10s %-15s %-10s %12s %15s",
                        "Client Name", "SSN", "Acct Num", "Acct Type", "Status", "Balance", "Maturity Date") +
                                "\n\n";

                                // print accounts
        for (int index = 0; index < depositorAccounts.size(); index++){
            depositorInfo += depositorAccounts.get(index).toString() + "\n";
        }
        // total number of accounts
        depositorInfo += String.format("%n%80s: %d%n", "Total Number of Accounts: ",
                                            depositorAccounts.size());

        return depositorInfo;
    }

    // Account IInfor with History
    public String accountInfoHistory(String socialSecurityNumber){
        // returns a database of account receipts
        String transactionType = "Account Info History";
        // get depositor accounts
        ArrayList<Account> depositorAccounts = findDepositorAccounts(
                                                socialSecurityNumber, transactionType);
        // generate message
        String depositorInfo = "*".repeat(100) + // formatting
                                "\nTransaction Requested: " + transactionType +"\n" +
                                depositorAccounts.get(0).getDepositor().toString() + "\n";

        // No accounts found
        if(depositorAccounts.get(0).getDepositor().getName().getFirstName().equals(" ")){
            depositorInfo += "\nNo Accounts found for SSN: " + socialSecurityNumber + "\n";
            return depositorInfo; // return string if no accounts found
        }

        for (int acct = 0; acct < depositorAccounts.size(); acct++){
            // copy account and receipts
            Account account = depositorAccounts.get(acct);
            ArrayList<TransactionReceipt> accountReceipts = account.getAccountReceipts();
             // print boiler plate headline
            depositorInfo += "\n" + String.format("%-20s %-12s %-10s %-15s %-10s %12s %15s",
                        "Client Name", "SSN", "Acct Num", "Acct Type", "Status", "Balance", "Maturity Date") +
                                "\n";
            // print account
            depositorInfo += account.toString() + "\n\t\t\t\t" + "*".repeat(20) +
                            " Account Transactions " + "*".repeat(20) + "\n";

            // print receipt headline
            depositorInfo += String.format("%-10s %-20s %15s %10s %12s %25s%n", 
						"Date", "Transaction", "Amount", "Status",
                         "Balance", "Reason For Failure\n");

            for(int receipt = 0; receipt < accountReceipts.size(); receipt++){
                // print receipt
                depositorInfo += accountReceipts.get(receipt).toString();
            }

            depositorInfo += "\n" + "*".repeat(100);
        }

        depositorInfo += String.format("%n%80s: %d%n", "Total Number of Accounts: ",
                                            depositorAccounts.size());

        // return message
        return depositorInfo;
    }

    // Bank class open new account method
    public TransactionReceipt openNewAccount(Account bankAccount) {
        // Opens a new account in the bank and returns a transaction receipt
        String transactionType = "Open New Account"; // transaction type
        int accountIndex = getAccountIndex(bankAccount.getAccountNumber()); // acct index
        TransactionTicket transactionTicket = new TransactionTicket(); // new Ticket
        TransactionReceipt transactionReceipt = new TransactionReceipt(); // new Receipt

        if (bankAccount instanceof CDAccount cdAccount) {
            // Generate transaction ticket
            transactionTicket = new TransactionTicket(
                transactionType, // transaction type
                bankAccount.getAccountNumber(), // account Number
                bankAccount.getAccountType(), // account Type
                Calendar.getInstance(), // time now
                0.0, // no amount
                cdAccount.getCDTerm() // term of CD
            );

            transactionReceipt = new TransactionReceipt(
                transactionTicket, // generate transaction ticket
                cdAccount.getAccountBalance(), // get balance
                cdAccount.getAccountBalance(), // get balance
                true, // success
                ""
            );
        } else {
            // Generate Transaction Ticket
            transactionTicket = new TransactionTicket(
                transactionType, // transaction type
                bankAccount.getAccountNumber(), // account numbher
                bankAccount.getAccountType(), // account Type
                Calendar.getInstance(), // time now
                0.0, // no amount
                0 // no term
            );

            // Generate Transaction receipt
            transactionReceipt = new TransactionReceipt(
                transactionTicket, // transaction ticket
                bankAccount.getAccountBalance(), // account balance
                bankAccount.getAccountBalance(), // account Balance
                true, // success
                ""
            );
        }
        try {
            if (accountIndex != -1) {
                throw new NoAccountFoundException(
                    "Account Number: " + bankAccount.getAccountNumber() +
                    " already exists"
                );
            }
        } catch (NoAccountFoundException e){
            // return now account found
            return noAccountReceipt(transactionTicket, e);
        }
        addBankAccount(bankAccount); // add account 
        return transactionReceipt; // return receipt
    }

    // Bank Class toString Method
    public String toString(){
        // Write boiler plate headline
        String dataBase = "*".repeat(100) +
                        "\n\n" + "\t\tDatabase of Accounts" +
                        "\n\n" + String.format("%-20s %-12s %-10s %-15s %-10s %12s %15s%n%n",
                    "Client Name", "SSN", "Acct Num", "Acct Type", "Status", "Balance", "Maturity Date");
        
        // Print Accounts
        for (int index = 0; index < BankAccounts.size(); index++){
            dataBase += BankAccounts.get(index).toString() + "\n";
        }

        // Print Bank data
        dataBase += "\nTotal Checking Account Balance: " + 
                    Utilities.printBalance(getCheckingBalance()) + 
                    "\nTotal Savings Account Balance: " +
                    Utilities.printBalance(getSavingsBalance()) +
                    "\nTotal CD Account Balance: " +
                    Utilities.printBalance(getCDBalance()) +
                    "\n" + "*".repeat(100) +
                    "\n" + String.format("%80s: %d%n", "Number of Checking Accounts",
                                            getTotalCheckingAccounts()) +
                    String.format("%80s: %d%n", "Number of Savings Accounts",
                                            getTotalSavingsAccounts()) +
                    String.format("%80s: %d%n", "Number of CD Accounts",
                                            getTotalCDAccounts()) + "\n" +
                    String.format("%80s: %d%n", "Total Number of Accounts",
                                            getTotalAccounts()) +
                    String.format("%80s: %s%n", "Total Assets Under Mangement",
                                            Utilities.printBalance(getTotalBalance())) +
                    "\n" + "*".repeat(100) +"\n";
        
        // return database
        return dataBase;
    }

    public int getNumAccounts() throws IOException {
        File f = new File(ACCOUNTS_FILENAME);
        if (!f.exists()) return 0;
        long len = f.length();
        return (int) (len / Account.ACCOUNT_RECORD_SIZE);
    }

    public Account readAccount(int index) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(ACCOUNTS_FILENAME, "r")) {
            long fileLen = raf.length();
            int num = (int) (fileLen / Account.ACCOUNT_RECORD_SIZE);
            if (index < 0 || index >= num) throw new IndexOutOfBoundsException("Account index");
            raf.seek((long) index * Account.ACCOUNT_RECORD_SIZE);
            Account a = new Account();
            a.readFromRAF(raf);
            return a;
        }
    }

    public void writeAccount(int index, Account account) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(ACCOUNTS_FILENAME, "rw")) {
            long fileLen = raf.length();
            int num = (int) (fileLen / Account.ACCOUNT_RECORD_SIZE);
            if (index < 0 || index >= num) throw new IndexOutOfBoundsException("Account index");
            raf.seek((long) index * Account.ACCOUNT_RECORD_SIZE);
            account.writeToRAF(raf);
        }
    }

    public void appendAccount(Account account) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(ACCOUNTS_FILENAME, "rw")) {
            raf.seek(raf.length());
            account.writeToRAF(raf);
        }
    }

    public void deleteAccount(int index) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(ACCOUNTS_FILENAME, "rw")) {
            long fileLen = raf.length();
            int num = (int) (fileLen / Account.ACCOUNT_RECORD_SIZE);
            if (num == 0) throw new IllegalStateException("No accounts to delete");
            if (index < 0 || index >= num) throw new IndexOutOfBoundsException("Account index");
            int lastIndex = num - 1;
            if (index != lastIndex) {
                raf.seek((long) lastIndex * Account.ACCOUNT_RECORD_SIZE);
                Account lastAccount = new Account();
                lastAccount.readFromRAF(raf);
                raf.seek((long) index * Account.ACCOUNT_RECORD_SIZE);
                lastAccount.writeToRAF(raf);
            }
            long newLen = (long) (num - 1) * Account.ACCOUNT_RECORD_SIZE;
            raf.setLength(newLen);
        }
    }

    public void reloadTotals() throws IOException {
        savingsBalance = 0.0;
        checkingBalance = 0.0;
        cdBalance = 0.0;
        totalBalance = 0.0;

        int num = getNumAccounts();
        for (int i = 0; i < num; i++) {
            Account a = readAccount(i);
            double bal = a.getAccountBalance();
            String t = a.getAccountType() == null ? "" : a.getAccountType().toUpperCase();
            switch (t) {
                case "SAVINGS": savingsBalance += bal; break;
                case "CHECKING": checkingBalance += bal; break;
                case "CD": cdBalance += bal; break;
            }
            totalBalance += bal;
        }
    }

}

    