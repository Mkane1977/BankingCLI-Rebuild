package com.bank.model;

import java.math.BigDecimal;

public class BankAccount {
    private final int accountNumber;
    private final String accountType;
    private BigDecimal balance;
    private final Customer owner;


    public BankAccount(int accountNumber,String accountType,Customer owner){
        if(accountNumber <= 0){
            throw new IllegalArgumentException("Account must be greater than zero");
        }

        if(accountType == null || accountType.isBlank()){
            throw new IllegalArgumentException("Account type cannot be null or blank");
        }

        if(owner == null){
            throw new IllegalArgumentException("Owner cannot be null");
        }

        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = BigDecimal.ZERO;
        this.owner =  owner;

    }

    public int getAccountNumber(){
        return accountNumber;

    }
    public String getAccountType(){
        return accountType;
    }

    public BigDecimal getBalance(){
        return balance;
    }

    public Customer getOwner(){
        return owner;
    }

}
