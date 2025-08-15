package com.example.demo.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
    @Autowired
    User user;

    public Student(){
        System.out.println("Student initialization");
    }

    @PostConstruct
    public void init(){
        System.out.println("Student hashcode"+this.hashCode() + "User hashcode: "+ user.hashCode());
    }
}
