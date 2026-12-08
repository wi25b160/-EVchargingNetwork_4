package org.example;

import java.util.ArrayList;
import java.util.List;

public class CustomerManager {

    private final List<Customer> customers =
            new ArrayList<>();

    public Customer registerCustomer(String email) {
        if (findCustomer(email) != null) {
            throw new IllegalArgumentException(
                    "Email already registered");
        }

        Customer customer = new Customer(email);
        customers.add(customer);

        return customer;
    }

    public Customer findCustomer(String email) {
        for (Customer customer : customers) {
            if (customer.getEmail().equalsIgnoreCase(email)) {
                return customer;
            }
        }

        return null;
    }

    public List<Customer> getCustomers() {
        return List.copyOf(customers);
    }
}