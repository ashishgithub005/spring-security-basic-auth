package com.spirng.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class AuthenticationController {

    @GetMapping("/public")
    public String helloPublic(){

        return "public";
    }

    @GetMapping("/private")
    public String helloPrivate(){

        return "private";
    }
}
