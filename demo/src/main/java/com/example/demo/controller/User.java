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

    @Qualifier("onlineOrderObject")
    @Autowired
    Order onlineOrderObject;

    @Qualifier("offlineOrderObject")
    @Autowired
    Order offlineOrderObject;

    @PostMapping(path="/createOrder")
    public ResponseEntity<String> createOrder(@RequestParam boolean isOnlineOrder){
        if(isOnlineOrder){
            onlineOrderObject.createOrder();
        }else{
            offlineOrderObject.createOrder();
        }
        return ResponseEntity.ok("");
    }

}
