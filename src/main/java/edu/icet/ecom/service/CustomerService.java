package edu.icet.ecom.service;

import edu.icet.ecom.model.Customer;
import org.springframework.stereotype.Service;

import java.util.List;

public interface CustomerService {
    List<Customer> getAllCustomers();
    Customer getCustomerById();
    void addCustomer(Customer customer);
    void updateCustomer(Customer customer);
}
