package com.shoestore.model;

public class Customer {
 private final String name;
 public Customer(String name){if(name==null||name.isBlank())throw new IllegalArgumentException("Customer name required");this.name=name.trim();}
 public String getName(){return name;}
}
