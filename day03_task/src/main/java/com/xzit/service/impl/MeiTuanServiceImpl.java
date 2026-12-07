package com.xzit.service.impl;

import com.xzit.service.BuyService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class MeiTuanServiceImpl implements BuyService {
    @Override
    public void buy() {
        System.out.println("美团买菜");
    }
}
