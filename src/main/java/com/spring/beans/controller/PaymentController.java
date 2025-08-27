package com.spring.beans.controller;

import com.spring.beans.service.PaymentService;
import com.spring.beans.service.PhonePePaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private ApplicationContext applicationContext;

    @GetMapping
    public String makePayment(@RequestParam int amount) {
        return paymentService.makePayment(amount);
    }

    @GetMapping("beans")
    public String getBeanNames() {
        return applicationContext.getBean(PhonePePaymentService.class)
                .makePayment(100);
    }

}
