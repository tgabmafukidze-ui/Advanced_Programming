package com.shoestore.model;

public class Shoe {
 private final String id, brand, name, category, color; private final int size; private final double price; private int stock;
 public Shoe(String id,String brand,String name,String category,String color,int size,double price,int stock){
  if(id==null||id.isBlank()||brand==null||brand.isBlank()||name==null||name.isBlank()||category==null||category.isBlank()||color==null||color.isBlank()||size<1||price<0||!Double.isFinite(price)||stock<0) throw new IllegalArgumentException("Invalid shoe details");
  this.id=id;this.brand=brand;this.name=name;this.category=category;this.color=color;this.size=size;this.price=price;this.stock=stock;
 }
 public String getId(){return id;} public String getBrand(){return brand;} public String getName(){return name;} public String getCategory(){return category;} public String getColor(){return color;} public int getSize(){return size;} public double getPrice(){return price;} public int getStock(){return stock;}
 public void reduceStock(int quantity){if(quantity<=0||quantity>stock)throw new IllegalArgumentException("Insufficient stock");stock-=quantity;}
 public void restoreStock(int quantity){if(quantity<=0)throw new IllegalArgumentException("Invalid quantity");stock+=quantity;}
 @Override public String toString(){return brand+" "+name+" | EU "+size+" | "+color;}
}
