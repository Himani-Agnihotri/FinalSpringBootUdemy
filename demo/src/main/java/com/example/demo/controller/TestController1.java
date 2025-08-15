package com.example.demo.controller;

import com.example.demo.repository.User;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value="/api")
public class TestController1 {
    @Autowired
    User user;

    public TestController1(){
        System.out.println("Test Controller1 Initialization");
    }

    @PostConstruct
    public void init(){
        System.out.println("Test Controller1 initialization:"+ this.hashCode() + "User hashcode: "+ user.hashCode());
    }

    @GetMapping(path="/fetchUser")
    public ResponseEntity<String> getUserDetails(){
        System.out.println("getUserDetails1 API invoked");
        return ResponseEntity.status(HttpStatus.OK).body("Himani");
    }
    
}
