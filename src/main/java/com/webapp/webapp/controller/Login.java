package com.webapp.webapp.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Login {
    @RequestMapping("/login")
    public String login(){
        return "This is the login page";
    }    
}
