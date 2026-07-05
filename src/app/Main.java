package app;

import service.bankService;
import service.consoleImplement;

import java.util.Scanner;

public class Main {

    static void main(String[] args) {


        System.out.println("Welcome to console BANK");
        Scanner scan = new Scanner(System.in);
        bankService Bank1 = new consoleImplement();



        boolean reRun = true;
        while (reRun){
        System.out.println("""
                1) Open Account
                2) Deposit
                3) Withdraw
                4) Transfer
                5) Account Statement
                6) List Account
                7) Search Account by customer name
                0) Exit
                """);


        System.out.println("SELECT OPTIONS:");
        String choice = scan.nextLine().trim();
         System.out.println("SELECTED OPTION IS :" + choice);

         switch (choice){
             case "1" -> openAccount(scan , Bank1);
             case "2" -> deposit(scan ,Bank1);
             case "3" -> withdraw(scan, Bank1 );
             case "4" -> transfer(scan ,Bank1);
             case "5" -> statement(scan , Bank1);
             case "6" -> listAccount(scan ,Bank1);
             case "7" -> searchAccount(scan ,Bank1);
             case "0" -> reRun = false;
         }
        }



    }

    private static void openAccount(Scanner scan , bankService Bank1) {
        System.out.println("Customer name:");
       String name=  scan.nextLine().trim();
        System.out.println("Customer email:");
        String email =  scan.nextLine().trim();
        System.out.println("Account Type (SAVING/CURRENT):");
        String type = scan.nextLine().trim();
        System.out.println("Initial deposit (Optional, blank for 0):");
        String amountStr = scan.nextLine().trim();
        Double initial = Double.valueOf(amountStr);

        String accountNumber = Bank1.openAccount(name,email,type);

        if (initial > 0 )
            Bank1.deposit(accountNumber ,initial ,"Initial Deposit");


          System.out.println("Account Opened :" + accountNumber);


    }



    private static void deposit(Scanner scan , bankService Bank1) {
        System.out.println("Account Number :" );
        String accountNumber = scan.nextLine().trim();
        System.out.println("Enter Deposit Money :");
        Double Amount = Double.valueOf(scan.nextLine().trim());
        Bank1.deposit(accountNumber , Amount ,"Deposit");
        System.out.println("Money Deposited");
    }

    private static void withdraw(Scanner scan ,  bankService Bank1) {
        System.out.println("Account Number :" );
        String accountNumber = scan.nextLine().trim();
        System.out.println("Enter withdraw Amount  :");
        Double Amount = Double.valueOf(scan.nextLine().trim());
        Bank1.withdraw(accountNumber , Amount ,"withdraw");
        System.out.println("Money Withdrawal");
    }

    private static void transfer(Scanner scan , bankService Bank1) {
        System.out.println("From Account :");
        String from = scan.nextLine().trim();
        System.out.println("To Account :");
        String to = scan.nextLine().trim();
        System.out.println("Transfer Amount: ");
        Double Amount = Double.valueOf(scan.nextLine().trim());
        Bank1.tranfer(from , to , Amount , "Transfer");
        System.out.println("Transaction Completed");

    }

    private static void statement(Scanner scan ,  bankService Bank1) {
        System.out.println("Account No: ");
        String  accNo = scan.nextLine().trim();

        Bank1.statement(accNo).forEach(t-> System.out.println(t.getAccountNumber() + " | " + t.getAmount() + " | " +
                t.getType() + " | " + t.getTimeStamp() +" | " +t.getNote()));
    }

    private static void listAccount(Scanner scan, bankService Bank1) {
        Bank1.listAccount().forEach(A ->
                System.out.println(A.getAccountNumber() + " | " + A.getAccountType() +" | " + A.getBalance() ));
    }

    private static void searchAccount(Scanner scan ,bankService Bank1) {
        System.out.println("Enter Customer Name : ");
        String name = scan.nextLine().trim();
        Bank1.GetAccountByName(name).forEach(account ->
                System.out.println(account.getAccountNumber()+ " | " + account.getBalance() + " | " +
                        account.getAccountType() + " | " +account.getCustomerId()));
    }


}
