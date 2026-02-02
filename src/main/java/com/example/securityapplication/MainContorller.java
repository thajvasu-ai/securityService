package com.example.securityapplication;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class MainContorller {

    @RequestMapping("/welcome")
    public String home(){
        return "Welcome to home!";
    }

    @RequestMapping("/page")
    public String page(){
        return "Page 1 ";
    }




}
