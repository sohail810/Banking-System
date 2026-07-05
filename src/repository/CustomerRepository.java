package repository;

import domain.Account;
import domain.Customer;

import java.util.*;

public class CustomerRepository {
    public  final Map<String, Customer> customerMap = new HashMap<>();

    public List<Customer> findAll() {
        return new ArrayList<>(customerMap.values());
    }


    public void save(Customer customer) {
        customerMap.put(customer.getName() , customer);
    }


}
