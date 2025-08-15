package com.example.demo.controller;

import com.example.demo.repository.Student;
import com.example.demo.repository.User;
import jakarta.annotation.PostConstruct;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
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

    //@Autowired
    //Student student;

    public TestController1(){
        System.out.println("Test Controller1 Initialization");
    }

    /*@PostConstruct
    public void init(){
        System.out.println("Test Controller initialization:"+ this.hashCode()+"Student hashcode"+
                student.hashCode() + "User hashcode: "+ user.hashCode());
    }*/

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
