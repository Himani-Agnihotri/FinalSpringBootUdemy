package com.example.demo.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class User {

    String username;
    String email;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public User(){
        System.out.println("Created User");
    }

    public User(String username, String email){
        this.username = username;
        this.email = email;
        System.out.println("Username is: "+ username +  "Email is: "+ email);
    }
}
