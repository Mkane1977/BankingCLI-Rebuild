package com.bank.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {


    @Test
    public void shouldCreateBankAccountWithValidDetails() {
        Customer customer = new Customer("Jason", 1);
        BankAccount account = new BankAccount(12345, "Checking", customer);

        assertEquals(12345, account.getAccountNumber());
        assertEquals("Checking", account.getAccountType());
        assertEquals(BigDecimal.ZERO, account.getBalance());
        assertSame(customer, account.getOwner());
    }

    @Test
    public void shouldRejectZeroAccountNumber() {
        Customer customer = new Customer("John Smith", 1);
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(0, "Checking", customer);

        });
    }

    @Test
    public void shouldRejectNegativeAccountNumber() {
        Customer customer = new Customer("John Smith", 1);
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(-3, "Checking", customer);

        });
    }

    @Test
    public void shouldRejectNullAccountType() {
        Customer customer = new Customer("Jason", 1);
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(1234, null, customer);


        });

    }
    @Test
    public void shouldRejectEmptyAccountType() {
        Customer customer = new Customer("Jason", 1);
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(1234, "", customer);


        });

    }

    @Test
    public void shouldRejectWhitespaceOnlyAccountType() {
        Customer customer = new Customer("Jason", 1);
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(1234, "  ", customer);


        });

    }

    @Test
    public void shouldRejectNullOwner() {
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(1234, "Checking", null);


        });

    }

}