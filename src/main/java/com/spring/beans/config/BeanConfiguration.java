package com.spring.beans.config;

import com.spring.beans.service.PaymentService;
import com.spring.beans.service.PaytmPaymentService;
import com.spring.beans.service.PhonePePaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public PaymentService paymentService() {
        return new PhonePePaymentService();
    }

}
