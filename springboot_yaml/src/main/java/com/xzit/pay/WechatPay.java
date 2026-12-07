package com.xzit.pay;


import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class WechatPay implements Payment{
    @Override
    public void pay() {
        System.out.println("使用微信支付");
    }
}
