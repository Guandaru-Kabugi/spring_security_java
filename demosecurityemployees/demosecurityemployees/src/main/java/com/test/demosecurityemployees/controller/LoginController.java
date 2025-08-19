package com.test.demosecurityemployees.controller;

import com.test.demosecurityemployees.DTO.UserLogInDTO;
import com.test.demosecurityemployees.service.UserLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    @Autowired
    private UserLoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody UserLogInDTO logInDTO
            ){
        return new ResponseEntity<>(loginService.userLogin(logInDTO), HttpStatus.OK);
    }


}
