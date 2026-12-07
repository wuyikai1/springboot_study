package com.xzit.pay;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class AliPay implements Payment{
    @Override
    public void pay() {
        System.out.println("使用支付宝支付");
    }
}
