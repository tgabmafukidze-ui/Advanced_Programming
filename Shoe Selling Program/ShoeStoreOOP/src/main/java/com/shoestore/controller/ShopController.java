package com.shoestore.controller;

import com.shoestore.model.*;import com.shoestore.service.*;import java.util.*;
public class ShopController {
 private final Store store=new Store();private final ShoppingCart cart=new ShoppingCart();private final ShoeService shoeService=new ShoeService(store);private final CartService cartService=new CartService(cart);private final OrderService orderService=new OrderService();private final ReceiptService receiptService=new ReceiptService();
 public List<Shoe> search(String q){return shoeService.search(q);}public ShoppingCart cart(){return cart;}public void add(String id,int qty){cartService.add(store.find(id),qty);}public void remove(String id){cartService.remove(id);}
 public String checkout(String customer,Payment.Method method){Order o=orderService.checkout(new Customer(customer),cart,method);return receiptService.format(o,new Payment(method,o.getTotal()));}
}
