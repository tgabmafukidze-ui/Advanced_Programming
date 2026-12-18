package com.shoestore.service;

import com.shoestore.config.StoreSettings;
public class DiscountService {
 public double discount(double subtotal){if(subtotal<0||!Double.isFinite(subtotal))throw new IllegalArgumentException("Invalid subtotal");return subtotal>=StoreSettings.DISCOUNT_THRESHOLD?Math.round(subtotal*StoreSettings.DISCOUNT_RATE*100.0)/100.0:0.0;}
}
