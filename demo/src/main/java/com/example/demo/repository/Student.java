package com.example.demo.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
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
