package com.chirayuLearn.SpringOAuth2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/index")
    public String Gretting(){
        return "hello ji";
    }
}
