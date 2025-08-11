package com.securityDemo.SecurityExample.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/index")
    public String ilksayfa(){
        return "Merhaba";
    }
    @GetMapping("/admin")
    public String adminSayfa(){
        return "Merhaba";
    }
}
