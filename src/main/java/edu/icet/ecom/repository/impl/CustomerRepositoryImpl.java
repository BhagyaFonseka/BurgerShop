package edu.icet.ecom.repository.impl;

import edu.icet.ecom.model.Customer;
import edu.icet.ecom.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CustomerRepositoryImpl implements CustomerRepository {

    private final JdbcTemplate template;

    @Override
    public List<Customer> getAllCustomers() {
        return List.of();
    }

    @Override
    public Customer getCustomerById() {
        return null;
    }

    @Override
    public void addCustomer(Customer customer) {
        String sql = "INSERT INTO customer (customer_id, last_name, first_name, contact_number, address) VALUES (?, ?, ?, ?, ?)";

        template.update(sql,
                customer.getCustomer_id(),
                customer.getLast_name(),
                customer.getFirst_name(),
                customer.getContact_number(),
                customer.getAddress());


    }

    @Override
    public void updateCustomer(Customer customer) {
        System.out.println(customer);
    }
}
