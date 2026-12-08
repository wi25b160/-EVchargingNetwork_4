package org.example;

public class Customer {

    private final String email;
    private final PrepaidAccount prepaidAccount;

    public Customer(String email) {
        this.email = email;
        this.prepaidAccount = new PrepaidAccount();
    }

    public String getEmail() {
        return email;
    }

    public PrepaidAccount getPrepaidAccount() {
        return prepaidAccount;
    }
}