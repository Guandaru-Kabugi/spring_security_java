package com.learn.security;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class DemoController {

    @GetMapping("/secured")
    public ResponseEntity<String> securedEndPoint(){
        return ResponseEntity.ok("This is a secure endpoint");
    }
    @GetMapping("/public")
    public ResponseEntity<String> publicEndPoint(){
        return ResponseEntity.ok("This is a public endpoint");
    }


}
