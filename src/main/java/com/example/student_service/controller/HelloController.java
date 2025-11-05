package com.example.student_service.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello")
public class HelloController {
    @GetMapping
    public String sayHello(){
        return "Hii Hello";
    }
    @PostMapping
    public String sayHiiToName(){
        String name = "uday";
        return "Hii "+name;
    }
    //get post put delete
}
