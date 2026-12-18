package com.shoestore.service;

import com.shoestore.model.Payment;
public class PaymentService {
 // Classroom simulation only: no real card details, bank, or payment gateway.
 public void validate(Payment payment,double due){if(payment.getAmount()+0.00001<due)throw new IllegalArgumentException("Payment amount is insufficient");}
}
