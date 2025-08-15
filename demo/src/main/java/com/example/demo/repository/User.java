package com.example.demo.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class User {
    public User(){
        System.out.println("User initialization");
    }

    @PostConstruct
    public void init(){
        System.out.println("User hashcode"+this.hashCode());
    }
}
