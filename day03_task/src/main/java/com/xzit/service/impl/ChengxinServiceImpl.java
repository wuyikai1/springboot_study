package com.xzit.service.impl;

import com.xzit.service.BuyService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class ChengxinServiceImpl implements BuyService {
    @Override
    public void buy() {
        System.out.println("橙心优选");
    }
}
