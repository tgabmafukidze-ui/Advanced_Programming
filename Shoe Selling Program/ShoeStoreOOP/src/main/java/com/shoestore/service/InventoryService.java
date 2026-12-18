package com.shoestore.service;

import com.shoestore.model.*;
public class InventoryService {
 public void reserve(ShoppingCart cart){for(CartItem i:cart.getItems())if(i.getQuantity()>i.getShoe().getStock())throw new IllegalArgumentException("Insufficient stock: "+i.getShoe().getName());for(CartItem i:cart.getItems())i.getShoe().reduceStock(i.getQuantity());}
}
