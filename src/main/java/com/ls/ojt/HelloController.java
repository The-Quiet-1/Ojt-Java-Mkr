package com.ls.ojt;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("")
    public String Home(){
        return "Yeah..🚀, Your Spring-Boot Application is Running..";
    }
    
    @GetMapping("/hello")
    static String printHello(){
        return "Welcome to the Springboot Hello page";
    }
    
}