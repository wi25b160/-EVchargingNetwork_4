package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerStepDefinitions {

    private final CustomerManager manager = new CustomerManager();
    private Customer customer;
    private String registeredEmail;
    private boolean registrationRejected;
    private boolean topUpRejected;

    @Given("no Customer exists with email {string}")
    public void noCustomerExists(String email) {
        assertNull(manager.findCustomer(email));
    }

    @When("a Customer registers with email {string}")
    public void registerCustomer(String email) {
        customer = manager.registerCustomer(email);
    }

    @Then("the Customer should be registered")
    public void customerShouldBeRegistered() {
        assertNotNull(customer);
        assertEquals(customer,
                manager.findCustomer(customer.getEmail()));
    }

    @Given("a Customer is registered with email {string}")
    public void customerIsRegistered(String email) {
        registeredEmail = email;
        customer = manager.registerCustomer(email);
    }

    @When("another Customer tries to register with the same email")
    public void duplicateRegistration() {
        try {
            manager.registerCustomer(registeredEmail);
        } catch (IllegalArgumentException e) {
            registrationRejected = true;
        }
    }

    @Then("the registration should be rejected")
    public void registrationShouldBeRejected() {
        assertTrue(registrationRejected);
        assertEquals(1, manager.getCustomers().size());
    }

    @Given("a Customer has an Account Balance of {int}")
    public void customerHasBalance(int balance) {
        customer = manager.registerCustomer(
                "test@example.com");

        if (balance > 0) {
            customer.getPrepaidAccount()
                    .topUp(BigDecimal.valueOf(balance));
        }
    }

    @When("the Customer makes a Top-Up of {int}")
    public void customerMakesTopUp(int amount) {
        try {
            customer.getPrepaidAccount()
                    .topUp(BigDecimal.valueOf(amount));
        } catch (IllegalArgumentException e) {
            topUpRejected = true;
        }
    }

    @Then("the Account Balance should be {int}")
    public void checkBalance(int expected) {
        assertEquals(0,
                customer.getPrepaidAccount()
                        .getBalance()
                        .compareTo(BigDecimal.valueOf(expected)));
    }

    @Then("the Top-Up should be rejected")
    public void topUpShouldBeRejected() {
        assertTrue(topUpRejected);
    }

    @Then("the Account Balance should remain {int}")
    public void balanceShouldRemain(int expected) {
        checkBalance(expected);
    }

    @Then("the Customer should have prepaid funds")
    public void customerHasPrepaidFunds() {
        assertTrue(customer.getPrepaidAccount()
                .hasPrepaidFunds());
    }

    @Then("the Customer should not have prepaid funds")
    public void customerHasNoPrepaidFunds() {
        assertFalse(customer.getPrepaidAccount()
                .hasPrepaidFunds());
    }
}