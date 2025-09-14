package com.webapp.webapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class Home{
    @RequestMapping("/") 
    public String greet(){
        return "Welcome to my home page";
    }

    @RequestMapping("/about")
    public String about() {
        return "This is going to be a great tutorial";
    }
    
    
}