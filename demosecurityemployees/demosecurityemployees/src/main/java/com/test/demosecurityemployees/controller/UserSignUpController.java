package com.test.demosecurityemployees.controller;

import com.test.demosecurityemployees.DTO.UserSignUpDTO;
import com.test.demosecurityemployees.service.UserSignUpService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserSignUpController {

    private final UserSignUpService userSignUpService;

    public UserSignUpController(UserSignUpService userSignUpService) {
        this.userSignUpService = userSignUpService;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> registerUser(@Valid @RequestBody UserSignUpDTO signUpDTO){
        try{
            return new ResponseEntity<>(userSignUpService.registerUser(signUpDTO), HttpStatus.CREATED);
        }catch(Exception e){
            throw new RuntimeException(e.getMessage());

        }
    }
}
