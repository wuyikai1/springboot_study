package com.xzit.comtroller;

import com.xzit.service.BuyService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("buy")
public class BuyController {
    @Resource
    private BuyService buyService;
    @GetMapping
    public Object testBuy(){
        buyService.buy();
        return "ok";
    }
}
