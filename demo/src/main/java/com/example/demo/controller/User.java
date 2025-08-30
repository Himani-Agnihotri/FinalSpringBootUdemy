package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.repository.Order;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value="/api")
public class User {

    @Autowired
    Order order;

    @PostMapping(path="/createOrder")
    public ResponseEntity<String> createOrder(@RequestParam boolean isOnlineOrder){
        order.createOrder();
        return ResponseEntity.ok("");
    }

}
