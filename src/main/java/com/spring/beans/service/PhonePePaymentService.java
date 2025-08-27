package com.spring.beans.service;

//@Service
public class PhonePePaymentService implements PaymentService{

    @Override
    public String makePayment(int amount) {
        return "Phone Pe Payment Success" + amount;
    }

}
