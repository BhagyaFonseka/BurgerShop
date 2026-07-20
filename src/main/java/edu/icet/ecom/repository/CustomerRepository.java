package edu.icet.ecom.repository;

import edu.icet.ecom.model.Customer;

import java.util.List;

public interface CustomerRepository {
    List<Customer> getAllCustomers();
    Customer getCustomerById();
    void addCustomer(Customer customer);
    void updateCustomer(Customer customer);
}
