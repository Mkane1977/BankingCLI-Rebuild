package com.bank.model;

public class Customer {
  private  String name;
  private  int customerId;


  public  Customer(String name, int customerId){
      if(name == null || name.isBlank()){
          throw new IllegalArgumentException("Name cannot be null or blank");
      }
        this.name= name;
        this.customerId = customerId;

    }

    public String getName(){
      return name;

    }

    public int getCustomerId(){
      return customerId;

    }
}
