package com.shoestore.model;

public class CartItem {
 private final Shoe shoe; private int quantity;
 public CartItem(Shoe shoe,int quantity){if(shoe==null||quantity<=0)throw new IllegalArgumentException("Invalid cart item");this.shoe=shoe;this.quantity=quantity;}
 public Shoe getShoe(){return shoe;} public int getQuantity(){return quantity;}
 public void increase(int n){if(n<=0)throw new IllegalArgumentException("Invalid quantity");quantity+=n;}
 public double getLineTotal(){return shoe.getPrice()*quantity;}
}
