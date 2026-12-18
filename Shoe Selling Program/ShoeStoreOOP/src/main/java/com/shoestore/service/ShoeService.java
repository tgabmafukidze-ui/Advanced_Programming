package com.shoestore.service;

import com.shoestore.model.*;import java.util.*;import java.util.stream.*;
public class ShoeService {
 private final Store store;public ShoeService(Store store){this.store=store;}
 public List<Shoe> search(String query){String q=query==null?"":query.trim().toLowerCase(Locale.ROOT);return store.getShoes().stream().filter(s->(s.getBrand()+" "+s.getName()+" "+s.getCategory()+" "+s.getSize()).toLowerCase(Locale.ROOT).contains(q)).collect(Collectors.toList());}
}
