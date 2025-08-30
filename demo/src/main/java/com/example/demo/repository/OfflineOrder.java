package com.example.demo.repository;

public class OfflineOrder implements Order{

    public OfflineOrder(){
        System.out.println("Offline Order");
    }

    @Override
    public void createOrder() {
        System.out.println("Created Offline Order");
    }
}
