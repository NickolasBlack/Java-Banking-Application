import java.io.*;
import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.text.ParseException;

public class HW8 {
    public static void main(String[] args) throws IOException {

         // Open Input Test cases File
        File testFile = new File("myTestCases.txt");
        // Create Scanner Object
        Scanner kybd = new Scanner(testFile);
        // Intialize output file
        PrintWriter outFile = new PrintWriter("pgmOutput.txt");

        // Write Boiler Plate head line to file
        outFile.println("Nickolas Black");
		outFile.println("CISC 3115");
		outFile.println("Homework 7: Bank Accounts - " +
						"Using Inheritance, Polymorphism, Abstract Classes, and Methods");
		outFile.println();

        // Declare Bank Object and intial variables
        Bank Enterprise = new Bank();
        char choice; // menu item selected
        boolean notDone = true; // loop control flag

        // read and print data
        readAccounts(Enterprise); // read in data
        printAccounts(Enterprise, outFile); // print accounts

        // Prompt fro transactions and call function to print transaction
        do {
            // Print Menu
            menu();
            choice = kybd.next().charAt(0);
            switch(choice){
                case 'b':
                case 'B':
                    // call Balance method
                    balance(Enterprise, outFile, kybd);
                    break;
                case 'c':
                case 'C':
                    // call clear check
                    clearCheck(Enterprise, outFile, kybd);
                    break;
                case 'd':
                case 'D':
                    // call Deposit Method
                    deposit(Enterprise, outFile, kybd);
                    break;
                case 'h':
                case 'H':
                    // call account infor with historu
                    accountInfoHistory(Enterprise, kybd, outFile);
                    break;
                case 'i':
                case 'I':
                    // call account Info
                    accountInfo(Enterprise, kybd, outFile);
                    break;
                case 'n':
                case 'N':
                    // call New Account Method
                    newAccount(Enterprise, kybd, outFile);
                    break;
                case 'q':
                case 'Q':
                    // Quit and print database
                    notDone = false; // set not done to false
                    printAccounts(Enterprise, outFile); // print accounts
                    break;
                case 'r':
                case 'R':
                    // Call Open account method
                    openAccount(Enterprise, kybd, outFile);
                    break;
                case 's':
                case 'S':
                    // call close account
                    closeAccount(Enterprise, kybd, outFile);
                    break;
                case 'w':
                case 'W':
                    // call withdrawl method
                    withdrawl(Enterprise, outFile, kybd);
                    break;
                case 'x':
                case 'X':
                    // call delete account
                    deleteAccount(Enterprise, kybd, outFile);
                    break;
                default:
                    // Print error
                    outFile.println("Error: " + choice + 
                                    " is an invalid selection -  try again");
	                outFile.println();
	                outFile.flush();
	                break;
            }
    
        } while (notDone);

        // Close objects
        outFile.close();
        kybd.close();
    }

     /* Method menu()
	 * Input:
	 *  none
	 * Process:
	 *  Prints the menu of transaction choices
	 * Output:
	 *  Prints the menu of transaction choices
	 */
	public static void menu()
	{
	    System.out.println();
	    System.out.println("Select one of the following transactions:");
	    System.out.println("\t****************************");
	    System.out.println("\t    List of Choices         ");
	    System.out.println("\t****************************");
	    System.out.println("\t     W -- Withdrawal");
	    System.out.println("\t     D -- Deposit");
		System.out.println("\t     C -- Clear Check");
	    System.out.println("\t     N -- New Account");
	    System.out.println("\t     B -- Balance Inquiry");
		System.out.println("\t     I -- Account Info");
        System.out.println("\t     S -- Close Account");
        System.out.println("\t     R -- Re-Open Account");
	    System.out.println("\t     X -- Delete Account");
	    System.out.println("\t     Q -- Quit");
	    System.out.println();
	    System.out.print("\tEnter your selection: ");
	}

    /* readAccounts() Method
    * Bank Enterprise = array of bank accounts
    * Process: Reads the initial database of bank account data. Accounts have 
     * a first and last name, social security number, account number, account type
     * and balance.
    * Output:
     * fills in the initial bank accounts array and returns the number of active accounts 
    */
    public static void readAccounts(Bank Enterprise) throws IOException {
         // Declare initial variable
        String line; // line holder variable
        int numberOfAccounts = 0;
        // Declare max number of accounts
        final int MAX_NUM = 100;
        // create file object
        File dbFile = new File("initAccounts.txt");
        // Initialize scanner object
        Scanner sc = new Scanner(dbFile);
        // Initialize simple date format
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");

        // Loop Through Data inputs
        while (sc.hasNext() && numberOfAccounts < MAX_NUM){
            // Read the next line and tokenize string
            line = sc.nextLine();
            String[] tokens = line.split(" ");

            String firstName = tokens[0]; // first name\
            String lastName = tokens[1]; // last name
            String ssn = tokens[2]; // social security number
            Integer accountNumber = Integer.parseInt(tokens[3]); // account number
            String accountType = tokens[4]; // account type
            Double accountBalance = Double.parseDouble(tokens[5]); // account balance

            // initialize maturity date
            Calendar maturityDate = null;
            if (tokens.length == 7){
                // if there is a maturity date
                try {
                    // Set to set maturity date
                    Date date = sdf.parse(tokens[6]);
                    maturityDate = Calendar.getInstance();
                    maturityDate.setTime(date);
                } catch (Exception e){
                    // Print error to console
                    System.out.println("Invalid date format for account number: "
                                        + tokens[3]);
                }
            }

            // Intialize objects
            Name fullName = new Name(firstName, lastName); // Name
            Depositor depositor = new Depositor(fullName, ssn); // depositor

            // fix the constructors
            switch(accountType){
                case "Checking":
                // Add checking account
                    Enterprise.addBankAccount(
                        new CheckingAccount(
                            depositor, // depositor
                            accountNumber, // account number
                            true, // accountStatus
                            accountBalance) // account balance
                    );      
                    break;
                case "Savings":
                // add savings account
                    Enterprise.addBankAccount(
                        new SavingsAccount(
                            depositor, // depositor
                            accountNumber, // account number
                            true, // account status
                            accountBalance // account balance
                        )
                    );
                    break;
                case "CD":
                // Add CD account
                    Enterprise.addBankAccount(
                        new CDAccount(
                            depositor, // depositor
                            accountNumber, // account number
                            true, 
                            accountBalance, // account balance
                            maturityDate // maturity date
                        )
                    );
                    break;
            }
        }
        sc.close();
    }

    /* Method printAccounts:
	 * Input:
	 * Bank Enterprise = Array of bank accounts
	 *  outFile - reference to the output file
	 * Process:
	 *  Prints the database of bank accounts
	 * Output:
	 *  A formated table of client bank accounts
	*/
    public static void printAccounts(Bank Enterprise, PrintWriter outFile){
        outFile.print(Enterprise); // print accounts
    }

    /* Method balance:
	 * Input:
	 *  Bank Enterprise = Bank
	 *  outFile - reference to output file
	 *  kybd - reference to the "test cases" input file
	 * Process:
	 *  Prompts for the requested account
	 *  Calls findAcct() to see if the account exists
	 *  If the account exists, the balance is printed
	 *  Otherwise, an error message is printed
	 * Output:
	 *  If the account exists, the balance is printed
	 *  Otherwise, an error message is printed
	 */
    public static void balance(Bank Enterprise, PrintWriter outFile,
                                Scanner kybd){
        // Initial variables
        String transactionType = "Balance"; // Transaction type
        String depositorName; // Depositor name

        // generate transaction ticket
        TransactionTicket transactionTicket = generateTransactionTicket(
            Enterprise, // bank
            transactionType, // transaction type
            kybd // scanner
        );

        // Get depositor name and perform transaction
        depositorName = Enterprise.getDepositorName(transactionTicket.getAccountNumber());
        TransactionReceipt transactionReceipt = Enterprise.getBalance(transactionTicket);

        outFile.println(transactionReceipt.printReceipt(depositorName));
        if(transactionReceipt.getTransactionSuccess()){
            outFile.println("Current Balance: " + 
                            Utilities.printBalance(transactionReceipt.getPostTransactionBalance()));
            outFile.println(); // formatting
        } else {
            outFile.println("Error: " + transactionReceipt.getReasonForFailure());
            outFile.println(); // formatting
        }
    }

    /* Method deposit:
	 * Input:
	 *  Bank Enterprise = Bank
	 *  outFile - reference to the output file
	 *  kybd - reference to the "test cases" input file
	* Process:
	 *  Prompts for the requested account
	 *  Calls findacct() to see if the account exists
	 *  If the account exists, prompts for the amount to deposit
	 *  If the amount is valid, it makes the deposit and prints the new balance
	 *  Otherwise, an error message is printed
	 * Output:
	 *  For a valid deposit, the deposit transaction is printed
	 *  Otherwise, an error message is printed
	 */
    public static void deposit(Bank Enterprise, PrintWriter outFile,
                                Scanner kybd){
        // Initial variable
        String transactionType = "Deposit"; // transaction type
        String depositorName; // depositor name
        // Generate Transaction Ticket
        TransactionTicket transactionTicket = generateTransactionTicket(
            Enterprise, 
            transactionType,
            kybd);
        // Get Depositor name and perform transaction
        depositorName = Enterprise.getDepositorName(transactionTicket.getAccountNumber());
        TransactionReceipt transactionReceipt = Enterprise.makeDeposit(transactionTicket);

        outFile.println(transactionReceipt.printReceipt(depositorName));
        if (transactionReceipt.getTransactionSuccess()){
            // Print successful transaction string
            outFile.println("Account Balance: " + 
                            Utilities.printBalance( // Account balance
                                transactionReceipt.getPreTransactionBalance()
                            ) +
                            "\t\t| Amount to Deposit: " + 
                            Utilities.printBalance( // old Amount balance
                                transactionReceipt.getTransactionTicket().getTransactionAmount())
                            );
            outFile.println("New Balance: " + 
                            Utilities.printBalance( // new account balance
                                transactionReceipt.getPostTransactionBalance())
                            );
            outFile.println(); // formatting
        } else {
            // Print reason for failure
            outFile.println("Error: " + transactionReceipt.getReasonForFailure());
            outFile.println();
        }
    }

    /* Method Withdrawl:
	 * Input:
	 *  Bank Enterprise = Bank
	 *  outFile - reference to the output file
	 *  kybd - reference to the "test cases" input file
	* Process:
	 *  Prompts for the requested account
	 *  Calls findacct() to see if the account exists
	 *  If the account exists, prompts for the amount to withdraw
	 *  If the amount is valid, it makes the withdrawl and prints the new balance
	 *  Otherwise, an error message is printed
	 * Output:
	 *  For a valid withdrawl, the deposit transaction is printed
	 *  Otherwise, an error message is printed
	 */
    public static void withdrawl(Bank Enterprise, PrintWriter outFile,
                                Scanner kybd){
        // Initial variable 
        String transactionType = "Withdrawl"; // transaction type
        String depositorName; // depositor name
        // Generate Transaction ticket
        TransactionTicket transactionTicket = generateTransactionTicket(
            Enterprise, // Bank
            transactionType, // Transaction type
            kybd // keyboard
        );

        // get Depositor name and perform transaction
        depositorName = Enterprise.getDepositorName(transactionTicket.getAccountNumber());
        TransactionReceipt transactionReceipt = Enterprise.makeWithdrawl(transactionTicket);

        outFile.println(transactionReceipt.printReceipt(depositorName));
        if (transactionReceipt.getTransactionSuccess()){
            // print successful transaction string
            outFile.println("Account Balance: " +
                            Utilities.printBalance(
                                transactionReceipt.getPreTransactionBalance()
                            ) +
                            "\t\t| Amount to Withdraw: " +
                            Utilities.printBalance(
                                transactionReceipt.getTransactionTicket().getTransactionAmount()
                            ));
            outFile.println("New Balance: " +
                            Utilities.printBalance(
                                transactionReceipt.getPostTransactionBalance()
                            ));
            outFile.println();
        } else {
            // print failure reason
            outFile.println("Error: " + transactionReceipt.getReasonForFailure());
            outFile.println("Balance: " + 
                            Utilities.printBalance(
                                transactionReceipt.getPostTransactionBalance()
                            ) +
                            "\t\t| Amount to Withdraw: " +
                            Utilities.printBalance(
                                transactionReceipt.getTransactionTicket().getTransactionAmount()
                            ));
            outFile.println();
        }

    }

    /* Method Clear Checkl:
	 * Input:
	 *  Bank Enterprise = Bank
	 *  outFile - reference to the output file
	 *  kybd - reference to the "test cases" input file
	* Process:
	 *  Prompts for the requested account number
	 *  Calls findacct() to see if the account exists
	 *  If the account exists, prompts for the amount to withdraw
	 *  If the amount is valid, it makes the withdrawl and prints the new balance
	 *  Otherwise, an error message is printed
	 * Output:
	 *  For a valid withdrawl, the deposit transaction is printed
	 *  Otherwise, an error message is printed
	 */
    public static void clearCheck(Bank Enterprise, PrintWriter outFile,
                                    Scanner kybd){
        // Prompt user for account number
		System.out.println("Enter account number: ");
		int requestedAccountNumber = kybd.nextInt();
        // Get depositor name
        String depositorName = Enterprise.getDepositorName(requestedAccountNumber);
		// Prompt user for Check amount
		System.out.println("Enter Check Amount: ");
		double checkAmount = kybd.nextDouble();
		// Prompt user for check date
		System.out.println("Enter Check Date: (mm/dd/yyyy): ");
		String date = kybd.next();

        // Format date
		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
		sdf.setLenient(false);

        Date ckDt = null;
		try {
			// Try to parse date
			date = date.trim();
			ckDt = sdf.parse(date); // set check date
		} catch (ParseException e){
			// if Date format is invalid
			System.out.println("Invalid Date Format. Please enter as mm/dd/yyyy");
		}

        // Intialize calendar object
		Calendar checkDate = Calendar.getInstance();
		checkDate.setTime(ckDt);

        // initalize check
        Check checkToClear = new Check(
            requestedAccountNumber, // requested account number
            checkAmount, // check amount
            checkDate // date of check
        );

        // Clear check
        TransactionReceipt transactionReceipt = Enterprise.clearCheck(checkToClear);
        // Print Receipt
       outFile.println(transactionReceipt.printReceipt(depositorName));
       outFile.println(checkToClear);
       if (transactionReceipt.getTransactionSuccess()){
            outFile.println("Account Balance: " +
                            Utilities.printBalance(
                                transactionReceipt.getPreTransactionBalance()
                            ) +
                            "\t\t| New Balance: " +
                            Utilities.printBalance(
                                transactionReceipt.getPostTransactionBalance()
                            ));
            outFile.println();
       } else {
            outFile.println("Error: " + transactionReceipt.getReasonForFailure());
            outFile.println();
       }
    }

    // Open new account Method
    public static void newAccount(Bank Enterprise, Scanner kybd, PrintWriter outFile){
        // Prompt user for new account number
        System.out.println();
        System.out.println("Enter new account number: ");
        int newAccountNumber = kybd.nextInt();
        // Prompt user for First name
        System.out.println("Enter Client's first name: ");
        String firstName = kybd.next();
        // Prompt user for last name
        System.out.println("Enter Client's last name: ");
        String lastName = kybd.next();
        // Prompt user for social security number
        System.out.println("Enter Client's Social Security Number: ");
        String ssn = kybd.next();
        // Prompt user for Account type
        System.out.println("Enter new account type: ");
        String accountType = kybd.next();

        // Initialize account
        // initialize new objects
        Name newName = new Name(firstName, lastName); // Name
        Depositor newDepositor = new Depositor(newName, ssn);
        Account newAccount = new Account();

        if (accountType.equals("CD")){
            // Prompt user for cd term
            System.out.println("Enter CD Term: (6, 12, 18, 24): ");
            int cdTerm = kybd.nextInt(); // new cd term
            System.out.println("Enter initial balance: ");
            double initialBalance = kybd.nextDouble();

            // Initialize CD account
            newAccount = new CDAccount(
                newDepositor, // new Depositor
                newAccountNumber, // account number
                true, // account open
                initialBalance, // intial balacne
                cdTerm // cd term 
            );
        } else if (accountType.equals("Savings")){
            // Intialize Savings Account
            newAccount = new SavingsAccount(
                newDepositor, // new depositor
                newAccountNumber, // new account number
                true, // true
                0.0 // no balance
            );
        } else if (accountType.equals("Checking")){
            // Initialize checking account
            newAccount = new CheckingAccount(
                newDepositor, // new depositor
                newAccountNumber, // account number
                true, // account open
                0.0 // no initial balance
            );
        }

        // Create new accounjt
        TransactionReceipt transactionReceipt = Enterprise.openNewAccount(newAccount);
        // print receipt
            outFile.println(transactionReceipt.printReceipt(newName.toString()));
            if (transactionReceipt.getTransactionSuccess()){
                outFile.println("Account Created - ");
                outFile.println(newAccount.toString());
                outFile.println();
            } else {
                outFile.println("Error: " + transactionReceipt.getReasonForFailure());
                outFile.println();
            }
    }

    /* Method Close Account:
	 * Input:
	 *  Bank Enterprise - Bank
	 *  outFile - reference to the output file
	 *  kybd - reference to the "test cases" input file
	* Process:
	 *  Prompts for the new account number
	 *  Calls findacct() to see if the account exists
	 *  If the account exists, throws an error that the account exist
	 *  If no account exists, changes the account status to closed
	 * Output:
	 *  Closed account
	 */
    public static void closeAccount(Bank Enterprise, Scanner kybd,
                                    PrintWriter outFile){
        String transactionType = "Close Account"; // transaction type
        String depositorName;

        // Prompt user for new account number
        System.out.println();
        System.out.println("Enter account number: ");
        int accountNumber = kybd.nextInt();

        // Get account Date
        Account accountCopy = Enterprise.getAccount(accountNumber); // account
        depositorName = Enterprise.getDepositorName(accountNumber); // name

        // Intialize transaction Ticket
        TransactionTicket transactionTicket = new TransactionTicket(
            transactionType, // transaction type
            accountNumber,
            accountCopy.getAccountType(),
            Calendar.getInstance(), // time now
            0.0, // amount
            0 // no cd term
        );

        // close account
        TransactionReceipt transactionReceipt = Enterprise.closeAccount(transactionTicket);
        // print receipt
        outFile.println(transactionReceipt.printReceipt(depositorName));
        if (transactionReceipt.getTransactionSuccess()){
            outFile.println("Account " + 
                                transactionReceipt.getTransactionTicket().getAccountNumber() +
                                " is now closed");
            outFile.println();
        } else {
            outFile.println("Error: " + transactionReceipt.getReasonForFailure());
            outFile.println();
        }
    }

    /* Method Open Account:
	 * Input:
	 *  Bank Enterprise - Bank
	 *  outFile - reference to the output file
	 *  kybd - reference to the "test cases" input file
	* Process:
	 *  Prompts for the new account number
	 *  Calls findacct() to see if the account exists
	 *  If the account exists, throws an error that the account exist
	 *  If no account exists, changes the account status to closed
	 * Output:
	 *  Closed account
	 */
    public static void openAccount(Bank Enterprise, Scanner kybd,
                                    PrintWriter outFile){
        // intial variables
        String depositorName; // client Name
        String transactionType = "Re-Open Account";

        // Prompt user for account number
        System.out.println();
        System.out.println("Enter account number:");
        int accountNumber = kybd.nextInt();

        // Get depositor data
        depositorName = Enterprise.getDepositorName(accountNumber);
        Account accountCopy = Enterprise.getAccount(accountNumber);

         // Intialize transaction Ticket
        TransactionTicket transactionTicket = new TransactionTicket(
            transactionType, // transaction type
            accountNumber,
            accountCopy.getAccountType(),
            Calendar.getInstance(), // time now
            0.0, // amount
            0 // no cd term
        );

        // Perform transaction
        TransactionReceipt transactionReceipt = Enterprise.reOpenAccount(transactionTicket);
        // print reciept results
        outFile.println(transactionReceipt.printReceipt(depositorName));
        if (transactionReceipt.getTransactionSuccess()){
            outFile.println("Account " + 
                                transactionReceipt.getTransactionTicket().getAccountNumber() +
                                " is now re-open");
            outFile.println();
        } else {
            outFile.println("Error: " + transactionReceipt.getReasonForFailure());
            outFile.println();
        }

    }

    /* Method Delete Account:
	 * Input:
	 *  Bank Enterprise - Bank
	 *  outFile - reference to the output file
	 *  kybd - reference to the "test cases" input file
	* Process:
	 *  Prompts for the new account number
	 *  Calls findacct() to see if the account exists
	 *  If the account exists, throws an error that the account doesn't exist
	 *  If account exists, deletes the account from the index
	 * Output:
	 *  Account deleted
	 */
    public static void deleteAccount(Bank Enterprise, Scanner kybd,
                                    PrintWriter outFile){
        // intial variables
        String depositorName; // client Name
        String transactionType = "Delete Account";

        // Prompt user for account number
        System.out.println();
        System.out.println("Enter account number:");
        int deleteAccountNumber = kybd.nextInt();

        // Get depositor data
        depositorName = Enterprise.getDepositorName(deleteAccountNumber);
        Account accountCopy = Enterprise.getAccount(deleteAccountNumber);

        // create transaction ticket
        TransactionTicket transactionTicket = new TransactionTicket(
            transactionType, // delete account
            deleteAccountNumber, // account number
            accountCopy.getAccountType(), // account type
            Calendar.getInstance(), // time now
            0.0, // no amount 
            0 // no term
        );

        // perform transaction and get receipt
        TransactionReceipt transactionReceipt = Enterprise.deleteAccount(transactionTicket);
        outFile.println(transactionReceipt.printReceipt(depositorName));
        if (transactionReceipt.getTransactionSuccess()){
            outFile.println("Account " + 
                                transactionReceipt.getTransactionTicket().getAccountNumber() +
                                " deleted");
            outFile.println();
        } else {
            outFile.println("Error: " + transactionReceipt.getReasonForFailure());
            outFile.println();
        }
    }

    /*
        Account Info Method
     */
    public static void accountInfo(Bank Enterprise, Scanner kybd,
                                    PrintWriter outFile){
        // Promput user for Social Security number
        System.out.println();
        System.out.println("Enter Client's Social Security Number: ");
        String ssn = kybd.next();

        String accountInfo = Enterprise.accountInfo(ssn);
        outFile.println(accountInfo);
    }

    /* Method Account Info with Transaction History:
	 * Input:
	 *  Bank Enterprise - Bank
	 *  outFile - reference to the output file
	 *  kybd - reference to the "test cases" input file
	* Process:
	 *  Prompts for Social Security Number
	 *  Calls findacct() to see if the account exists
	 *  If the account exists, throws an error that the ssn doesn't exist
	 *  If account exists, returns all the client accounts and thier transactions
	 * Output:
	 *  A formated chart of client accounts and their transactions
	 */
    public static void accountInfoHistory(Bank Enterprise, Scanner kybd, PrintWriter outFile){
        // Promput user for Social Security number
        System.out.println();
        System.out.println("Enter Client's Social Security Number: ");
        String ssn = kybd.next();

        String accountInfoHistory = Enterprise.accountInfoHistory(ssn);
        outFile.println(accountInfoHistory);
    }

     // Create transaction ticket
    public static TransactionTicket generateTransactionTicket(Bank Enterprise, String transactionType,
                                                            Scanner kybd){
        // determines whether a transaction is a cd or ther transaction. returns a CD transaction ticket
        // or regular transaction ticket. Need for when a maturity date or term of CD is needed
        // Enterprise = bank class
        // accountNumber = account Number
        int newCDTerm; // intialize term of CD
        int requestedAccountNumber; // accountNumber

        // Transactions
        switch(transactionType){
            case "Balance":
            // Prompt user for account Number
                System.out.println();
                System.out.println("Enter the Account Number");
                requestedAccountNumber = kybd.nextInt();

                // Get account
                Account account = Enterprise.getAccount(requestedAccountNumber);

                // Generate transaction ticket
                TransactionTicket transactionTicket = new TransactionTicket(
                    transactionType, // transaction type
                    requestedAccountNumber, // account number
                    account.getAccountType(), // account Type
                    Calendar.getInstance(), // time now
                    0.0, // just a balance request
                    0
                );
                return transactionTicket;
            case "Deposit":
                // prompt user for account data
                System.out.println();
                System.out.println("Enter the Account Number:");
                requestedAccountNumber = kybd.nextInt();
                // Prompt for deposit ammount
                System.out.println();
                System.out.println("Enter the amount to deposit:");
                Double amountToDeposit = kybd.nextDouble();

                // get Account 
                account = Enterprise.getAccount(requestedAccountNumber);

                if (account.getAccountType().equals("CD")){
                    System.out.println();
                    System.out.println("Enter new CD term: (6, 12, 18, 24 months)");
                    newCDTerm = kybd.nextInt();

                    // generate cd ticket
                    TransactionTicket TransactionTicket = new TransactionTicket(
                        transactionType, // transaction type
                        requestedAccountNumber, // account number
                        account.getAccountType(), // account type
                        Calendar.getInstance(), // times now
                        amountToDeposit, // transaction amount
                        newCDTerm // new cd term
                    );

                    // return cdtransaction ticket
                    return TransactionTicket;
                } else {
                    // Generate transaction ticket
                    transactionTicket = new TransactionTicket(
                        transactionType, // transaction type
                        requestedAccountNumber, // account number
                        account.getAccountType(), // account Type
                        Calendar.getInstance(), // time now
                        amountToDeposit, // transaction amount
                        0
                    );
                    return transactionTicket;
                }
            case "Withdrawl":
                // Request Account info from user
                System.out.println();
                System.out.println("Enter Account Number: ");
                requestedAccountNumber = kybd.nextInt();
                // Request Transaction Amount
                System.out.println();
                System.out.println("Enter amount to withdraw");
                Double amountToWithdraw = kybd.nextDouble();

                // Get Account
                account = Enterprise.getAccount(requestedAccountNumber);

                if(account.getAccountType().equals("CD")){
                    System.out.println();
                    System.out.println("Enter new CD term: (6, 12, 18, 24 months)");
                    newCDTerm = kybd.nextInt();

                    // generate cd ticket
                    transactionTicket = new TransactionTicket(
                        transactionType, // Transaction Type
                        requestedAccountNumber, // requested account number
                        account.getAccountType(), // account type
                        Calendar.getInstance(), // time now
                        amountToWithdraw, // transaction amount
                        newCDTerm // new cd term
                    );
                    // return cd transaction ticket
                    return transactionTicket;
                } else {
                    // Generate transaction Ticket
                    transactionTicket = new TransactionTicket(
                        transactionType, // transaction type
                        requestedAccountNumber, // account number
                        account.getAccountType(), // account type
                        Calendar.getInstance(),
                        amountToWithdraw,// transaction amount
                        0 // no CD term
                        
                    );
                    // return transaction ticket
                    return transactionTicket;
                }

                
            default:
                return Utilities.nullTransactionTicket(000000);   
        }
    }
    
}


