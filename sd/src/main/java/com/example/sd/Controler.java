package com.example.sd;

import org.springframework.web.bind.annotation.*

@RestController
public class Controler {

    @GetMapping("/index"){
    public String printhello(){
        return "hello world";
        }
    }
}
