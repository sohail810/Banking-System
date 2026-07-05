package repository;

import domain.Account;
import domain.Transaction;

import java.util.*;

public class TransactionRepository {
public  final Map<String , List<Transaction> > txtByAccount = new HashMap<>();

public  void  add(Transaction transaction){
//    txtByAccount.computeIfAbsent(transaction.getAccountNumber(),k-> new ArrayList<>()).add(transaction);
//
//                                   OR   both are same

     List<Transaction> list = txtByAccount.computeIfAbsent(transaction.getAccountNumber(),k-> new ArrayList<>());
     list.add(transaction);
}


      public List<Transaction> findByaccount(String accNo) {
    return new ArrayList<>(txtByAccount.getOrDefault(accNo, Collections.emptyList()));
    }
}
