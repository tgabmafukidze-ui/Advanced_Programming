package com.shoestore;
import com.shoestore.controller.ShopController;import com.shoestore.model.Payment;
public class Demo {public static void main(String[] args){ShopController shop=new ShopController();System.out.println("Catalog entries: "+shop.search("").size());shop.add("S001",1);shop.add("S002",1);System.out.println(shop.checkout("Demo Customer",Payment.Method.CASH));}}
