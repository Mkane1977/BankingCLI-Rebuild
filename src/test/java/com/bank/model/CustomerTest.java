package com.bank.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CustomerTest {

    @Test
    public void customerCanBeCreated(){

        Customer customer = new Customer("Jason",1);

        assertEquals("Jason",customer.getName());
        assertEquals(1,customer.getCustomerId());

    }


    @Test
    void  shouldRejectNullCustomerName(){

        assertThrows(IllegalArgumentException.class, () -> {
            new Customer(null, 1);
        });
    }

    @Test
    void  shouldRejectEmptyCustomerName(){

        assertThrows(IllegalArgumentException.class, () -> {
            new Customer("", 1);
        });
    }

    @Test
    void shouldRejectWhitespaceOnlyCustomerName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Customer("   ", 1);
        });
    }


    }

