package com.shoestore.model;

import java.util.*;
public class Store {
 private final List<Shoe> shoes=new ArrayList<>();
 public Store(){
 shoes.add(new Shoe("S001","Nike","Air Runner","Men","Black",42,89.99,8));
 shoes.add(new Shoe("S002","Adidas","Street Classic","Women","White",39,74.50,6));
 shoes.add(new Shoe("S003","Puma","Velocity","Men","Blue",43,65.00,5));
 shoes.add(new Shoe("S004","New Balance","Daily Walk","Women","Grey",38,99.00,4));
 shoes.add(new Shoe("S005","Converse","Canvas High","Unisex","Red",41,59.95,9));
 shoes.add(new Shoe("S006","Nike","Air Runner","Men","Black",43,89.99,3));
 shoes.add(new Shoe("S007","Adidas","Junior Sprint","Kids","Green",34,49.99,7));
 shoes.add(new Shoe("S008","Puma","Urban Flex","Unisex","White",40,69.90,0));
 }
 public List<Shoe> getShoes(){return Collections.unmodifiableList(shoes);}
 public Shoe find(String id){return shoes.stream().filter(s->s.getId().equals(id)).findFirst().orElseThrow(()->new IllegalArgumentException("Unknown shoe ID"));}
}
