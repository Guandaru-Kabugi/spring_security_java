package com.learn.security;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class AdminController {

    @GetMapping("/admin/dashboard")
    public ResponseEntity<String> adminDashboard(){
        return ResponseEntity.ok("Welcome to the admin dashboard");
    }

}
