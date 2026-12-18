package com.shoestore.service;

import com.shoestore.model.*;
public class CartService {
 private final ShoppingCart cart;public CartService(ShoppingCart cart){this.cart=cart;}
 public void add(Shoe shoe,int quantity){cart.add(shoe,quantity);}public void remove(String id){cart.remove(id);}public ShoppingCart getCart(){return cart;}
}
