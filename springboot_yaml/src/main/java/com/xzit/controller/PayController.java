package com.xzit.controller;


import com.xzit.pay.Payment;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("pay")
public class PayController {

    @Resource
    public Payment payment;

    @GetMapping
    public Object pay(){
        payment.pay();
        return "ok";
    }
}
