package com.learnwithalex.jwt_security.controller;

import com.learnwithalex.jwt_security.dto.LoginRequest;
import com.learnwithalex.jwt_security.dto.RegisterRequest;
import com.learnwithalex.jwt_security.dto.TokenPair;
import com.learnwithalex.jwt_security.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest request){
        authService.registerUser(request);
        return ResponseEntity.ok("User registered successfully.");
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest){

        TokenPair tokenPair = authService.login(loginRequest);
        return ResponseEntity.ok(tokenPair);

    }
}
