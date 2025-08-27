package com.spring.beans.service;

//@Service
public class PaytmPaymentService implements PaymentService{

    @Override
    public String makePayment(int amount) {
        return "Paytm Payment Success" + amount;
    }

}
