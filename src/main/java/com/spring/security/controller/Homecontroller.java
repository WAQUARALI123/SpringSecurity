package com.spring.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Homecontroller {

@GetMapping("/hello")

    public String hello(){
    return "Hello";
}

    @GetMapping("/admin/hello")
    public String sayAdminHello(){
        return "Hello Admin";
    }


    @GetMapping("/user/hello")
    public String sayUserHello(){
        return "Hello User";
    }

}
