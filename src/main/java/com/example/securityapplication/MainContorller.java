package com.example.securityapplication;

import org.springframework.security.access.prepost.PreAuthorize;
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

    @PreAuthorize("hasRole('ADMIN')")
    @RequestMapping("/admin")
    public String admin(){
        return "welcome admin!";
    }

    @PreAuthorize("hasRole('IT')")
    @RequestMapping("/it")
    public String it(){
        return "welcome it!";
    }



}
