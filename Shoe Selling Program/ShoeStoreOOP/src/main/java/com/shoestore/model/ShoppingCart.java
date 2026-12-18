package com.shoestore.model;

import java.util.*;
public class ShoppingCart {
 private final Map<String,CartItem> items=new LinkedHashMap<>();
 public void add(Shoe shoe,int quantity){if(shoe==null||quantity<=0)throw new IllegalArgumentException("Invalid item");int existing=items.containsKey(shoe.getId())?items.get(shoe.getId()).getQuantity():0;if(existing+quantity>shoe.getStock())throw new IllegalArgumentException("Not enough stock for "+shoe.getName());if(existing==0)items.put(shoe.getId(),new CartItem(shoe,quantity));else items.get(shoe.getId()).increase(quantity);}
 public void remove(String id){items.remove(id);} public void clear(){items.clear();}
 public List<CartItem> getItems(){return Collections.unmodifiableList(new ArrayList<>(items.values()));}
 public boolean isEmpty(){return items.isEmpty();}
 public double subtotal(){return items.values().stream().mapToDouble(CartItem::getLineTotal).sum();}
}
