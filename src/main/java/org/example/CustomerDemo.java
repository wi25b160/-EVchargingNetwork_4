package org.example;

import java.math.BigDecimal;

public class CustomerDemo {

    public static void main(String[] args) {

        CustomerManager manager = new CustomerManager();

        // Register five Customers
        for (int i = 1; i <= 5; i++) {
            manager.registerCustomer(
                    "customer" + i + "@example.com");
        }

        // Display registered Customers
        for (Customer customer : manager.getCustomers()) {
            System.out.println(customer.getEmail());
        }

        // Find Customer
        Customer customer = manager.findCustomer(
                "customer1@example.com");

        // Top-Up
        customer.getPrepaidAccount()
                .topUp(BigDecimal.valueOf(50));

        // Display Account Balance
        System.out.println("Account Balance: "
                + customer.getPrepaidAccount().getBalance()
                + " EUR");

        // Check prepaid funds
        System.out.println("Prepaid funds available: "
                + customer.getPrepaidAccount()
                .hasPrepaidFunds());
    }
}