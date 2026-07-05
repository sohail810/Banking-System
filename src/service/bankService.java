package service;

import domain.Account;
import domain.Customer;
import domain.Transaction;

import java.util.List;

public interface bankService {
    String openAccount(String name , String email , String accountType);

    List<Account> listAccount();

    void deposit( String accountNumber , Double Amount, String notes);

    void withdraw(String accountNumber, Double amount, String notes);

    void tranfer(String from, String to, Double amount, String notes);


    List<Transaction> statement(String accNo);


    List<Account> GetAccountByName(String name);

}
