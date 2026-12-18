package com.shoestore.model;

public class Payment {
 public enum Method { CASH, CARD_SIMULATED }
 private final Method method;private final double amount;
 public Payment(Method method,double amount){if(method==null||amount<0||!Double.isFinite(amount))throw new IllegalArgumentException("Invalid payment");this.method=method;this.amount=amount;}
 public Method getMethod(){return method;}public double getAmount(){return amount;}
}
