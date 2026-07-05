package service;

import domain.Account;
import domain.Customer;
import domain.Transaction;
import domain.Type;
import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import exception.TransferToOwnAccountException;
import exception.validationException;
import repository.AccountRepository;
import repository.TransactionRepository;
import repository.CustomerRepository;
import utils.Validation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class consoleImplement implements  bankService {

    AccountRepository accountRepository = new AccountRepository();
    TransactionRepository transactionRepository = new TransactionRepository();
    CustomerRepository  customerRepository = new CustomerRepository();


    // handle Validation Exceptions
   private final Validation<String> handlename = name->{
        if (name == null || name.isBlank()) throw  new validationException("Name is Not mentions");
    };
   private final Validation<String> handleEmail = email->{
        if (email == null || !email.contains("@")) throw  new validationException("Invalid Email Or Not mention");
    };

   private  final Validation<String> handleType = type -> {
       if (type == null || !(type.equalsIgnoreCase("SAVING") || type.equalsIgnoreCase("CURRENT")))
           throw new  validationException("Account type must be SAVING OR CURRENT");
   };

   private  final Validation<Double> handleAmount  = amount -> {
       if (amount <= 0 ) throw  new validationException("Enter Valid Amount ");

   };



    @Override
    public String openAccount(String name, String email, String accountType) {
        String customerId = UUID.randomUUID().toString();

       handlename.validate(name);
       handleEmail.validate(email);
       handleType.validate(accountType);
//        String accountNumber = UUID.randomUUID().toString();

        String accountNumber = getAccountNumber();

        Customer customer = new Customer(customerId , name , email);
        customerRepository.save(customer);

        Account account = new Account(accountNumber,customerId,0.0, accountType);
        accountRepository.save(account);
        return accountNumber;
    }

    private String getAccountNumber() {
        int size = accountRepository.findAll().size() + 1 ;
        String accountNumber = String.format("AC%06d" ,size);
        return accountNumber;
    }


    @Override
    public List<Account> listAccount() {
        return accountRepository.findAll().stream().sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public void deposit(String accountNumber, Double Amount, String notes) {

        handleAmount.validate(Amount);
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(()-> new AccountNotFoundException("Account Not Found :" + accountNumber));

        account.setBalance(account.getBalance() + Amount);
        Transaction transaction = new Transaction(UUID.randomUUID().toString() , Type.DEPOSIT , account.getAccountNumber() ,
                Amount , LocalDateTime.now() , notes);
        transactionRepository.add(transaction);

    }

    @Override
    public void withdraw(String accountNumber, Double Amount, String notes) {

        handleAmount.validate(Amount);
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(()-> new AccountNotFoundException("Account Not Found :" + accountNumber));
        if (account.getBalance().compareTo(Amount) < 0 )
            throw new InsufficientBalanceException("Insufficient  Balance  ");

        account.setBalance(account.getBalance() - Amount);
        Transaction transaction = new Transaction(UUID.randomUUID().toString() , Type.WITHDRAW , account.getAccountNumber() ,
                Amount , LocalDateTime.now() , notes);
        transactionRepository.add(transaction);
    }

    @Override
    public void tranfer(String from, String to, Double Amount, String notes) {
        if (from.equals(to))
            throw  new TransferToOwnAccountException("Cannot transfer to your own account ");
        Account fromAcc = accountRepository.findByNumber(from)
                .orElseThrow(()-> new AccountNotFoundException("Account Not Found :" + from));
        Account ToAcc = accountRepository.findByNumber(to)
                .orElseThrow(()-> new AccountNotFoundException("Account Not Found :" + to));

        handleAmount.validate(Amount);
        if (fromAcc.getBalance().compareTo(Amount) < 0)
            throw new InsufficientBalanceException("Insufficient  Balance ");

        fromAcc.setBalance(fromAcc.getBalance() - Amount);
        ToAcc.setBalance(ToAcc.getBalance() + Amount);


//        Transaction transaction = new Transaction(UUID.randomUUID().toString() , Type.WITHDRAW , account.getAccountNumber() ,
//                Amount , LocalDateTime.now() , notes);
//        transactionRepository.add(transaction);  ======= same things below ======

        transactionRepository.add(new Transaction(UUID.randomUUID().toString() , Type.TRANSFER_OUT , fromAcc.getAccountNumber() ,
                Amount , LocalDateTime.now() , notes));


        transactionRepository.add(new Transaction(UUID.randomUUID().toString() , Type.TRANSFER_IN , ToAcc.getAccountNumber() ,
                Amount , LocalDateTime.now() , notes));




    }

    @Override
    public List<Transaction> statement(String accNo) {
        return transactionRepository.findByaccount(accNo).stream()
                .sorted(Comparator.comparing(Transaction::getTimeStamp)).collect(Collectors.toList());
    }

    @Override
    public List<Account> GetAccountByName(String name) {
        String CustomerName = (name == null) ?  "" : name.toLowerCase();
        List<Account> result = new ArrayList<>();
        for (Customer c : customerRepository.findAll()){
            if (c.getName().toLowerCase().contains(CustomerName))
                result.addAll(accountRepository.findByCustomerId(c.getId()));
        }
        result.sort(Comparator.comparing(Account::getAccountNumber));
        return  result;

        //                  same thing below is Stream
//        return customerRepository.findAll().stream()
//                .filter(c -> c.getName().toLowerCase().contains(CustomerName))
//                .flatMap(c -> accountRepository.findByCustomerId(c.getId()).stream())
//                        .sorted(Comparator.comparing(Account::getAccountNumber))
//                        .collect(Collectors.toList());
    }

//    @Override
//    public List<Account> GetAccountByName(String name) {
//        return customerRepository.customerData(name).stream().flatMap(order-> order.getName(),);
//    }

//    @Override
//    public void statement(String accNo, String notes) {
//        Transaction acc_statement = (Transaction) transactionRepository.findByNumber(accNo)
//                .orElseThrow(()-> new RuntimeException("Account Not Found :" + accNo));
//
//        transactionRepository.findAll().stream()
//                .collect(Collectors.toList());
//
//
//    }


}
