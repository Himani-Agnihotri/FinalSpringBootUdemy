package com.example.demo.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Qualifier("offlineOrderObject")
@Component
public class OfflineOrder implements Order{

    public OfflineOrder(){
        System.out.println("Offline Order");
    }

    @Override
    public void createOrder() {
        System.out.println("Created Offline Order");
    }
}
