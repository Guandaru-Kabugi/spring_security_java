package com.learnwithalex.jwt_security.service;

import com.learnwithalex.jwt_security.dto.LoginRequest;
import com.learnwithalex.jwt_security.dto.RegisterRequest;
import com.learnwithalex.jwt_security.dto.TokenPair;
import com.learnwithalex.jwt_security.model.User;
import com.learnwithalex.jwt_security.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    //since we are dealing with databases, we need to pass transaction to prevent exceptions
    @Transactional
    public void registerUser(RegisterRequest registerRequest){

        //does user exist?
        if(userRepository.existsByUsername(registerRequest.getUsername())){
            throw new IllegalArgumentException("Username already exists.");
        }
        //create new user
        User user = User
                .builder()
                .fullName(registerRequest.getFullName())
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(registerRequest.getRole())
                .build();
        userRepository.save(user);

    }
    
    public TokenPair login(LoginRequest loginRequest){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        //set authentication in security context
        SecurityContextHolder.getContext().setAuthentication(authentication);

        //generate token pair
        return jwtService.generateTokenPair(authentication);

    }
    

}
