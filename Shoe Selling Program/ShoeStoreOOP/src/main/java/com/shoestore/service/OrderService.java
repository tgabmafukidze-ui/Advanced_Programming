package com.shoestore.service;

import com.shoestore.model.*;import java.util.*;import java.nio.file.*;import java.io.*;import java.nio.charset.StandardCharsets;
public class OrderService {
 private final DiscountService discounts=new DiscountService();private final InventoryService inventory=new InventoryService();private final PaymentService payments=new PaymentService();
 public Order checkout(Customer customer,ShoppingCart cart,Payment.Method method){if(cart.isEmpty())throw new IllegalArgumentException("Cart is empty");double subtotal=cart.subtotal(),discount=discounts.discount(subtotal),total=Math.round((subtotal-discount)*100.0)/100.0;Payment payment=new Payment(method,total);payments.validate(payment,total);
 List<String> lines=new ArrayList<>();for(CartItem item:cart.getItems())lines.add(item.getShoe().toString()+" x"+item.getQuantity()+" = EUR "+String.format(Locale.US,"%.2f",item.getLineTotal()));
 inventory.reserve(cart);Order order=new Order(UUID.randomUUID().toString().substring(0,8).toUpperCase(Locale.ROOT),customer.getName(),lines,subtotal,discount);cart.clear();return order;
 }
 public void saveReceipt(String receipt,Path destination)throws IOException{Files.createDirectories(destination.toAbsolutePath().getParent());Files.writeString(destination,receipt,StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);}
}
