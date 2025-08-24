package com.example.demo.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Qualifier("onlineOrderObject")
@Component
public class OnlineOrder implements Order{

    public OnlineOrder(){
        System.out.println("Online Order");
    }

    @Override
    public void createOrder() {
        System.out.println("Created Online Order");
    }
}
