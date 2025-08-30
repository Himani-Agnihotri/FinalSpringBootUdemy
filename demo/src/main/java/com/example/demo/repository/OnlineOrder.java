package com.example.demo.repository;

public class OnlineOrder implements Order{

    public OnlineOrder(){
        System.out.println("Online Order");
    }

    @Override
    public void createOrder() {
        System.out.println("Created Online Order");
    }
}
