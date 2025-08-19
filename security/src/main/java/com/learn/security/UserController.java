package com.learn.security;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class UserController {

    @GetMapping("/user/dashboard")
    public ResponseEntity<String> userDashBoard(){
        return ResponseEntity.ok("Welcome to user dashboard");
    }
}
