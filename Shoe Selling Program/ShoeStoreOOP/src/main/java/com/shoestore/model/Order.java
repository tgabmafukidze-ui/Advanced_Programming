package com.shoestore.model;

import java.time.LocalDateTime; import java.util.*;
public class Order {
 private final String id,customerName;private final LocalDateTime date;private final List<String> lines;private final double subtotal,discount,total;
 public Order(String id,String customerName,List<String> lines,double subtotal,double discount){this.id=id;this.customerName=customerName;this.date=LocalDateTime.now();this.lines=List.copyOf(lines);this.subtotal=subtotal;this.discount=discount;this.total=Math.round((subtotal-discount)*100.0)/100.0;}
 public String getId(){return id;}public String getCustomerName(){return customerName;}public LocalDateTime getDate(){return date;}public List<String> getLines(){return lines;}public double getSubtotal(){return subtotal;}public double getDiscount(){return discount;}public double getTotal(){return total;}
}
