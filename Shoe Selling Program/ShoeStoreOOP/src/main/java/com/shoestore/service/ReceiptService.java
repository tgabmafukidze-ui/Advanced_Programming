package com.shoestore.service;

import com.shoestore.model.*;import java.util.Locale;
public class ReceiptService {
 public String format(Order o,Payment p){StringBuilder b=new StringBuilder("SHOE STORE RECEIPT\nOrder: "+o.getId()+"\nCustomer: "+o.getCustomerName()+"\nDate: "+o.getDate()+"\n\n");for(String line:o.getLines())b.append(line).append('\n');b.append(String.format(Locale.US,"\nSubtotal: EUR %.2f\nDiscount: EUR %.2f\nTotal: EUR %.2f\nPayment: %s (simulated)\n",o.getSubtotal(),o.getDiscount(),o.getTotal(),p.getMethod()));return b.toString();}
}
