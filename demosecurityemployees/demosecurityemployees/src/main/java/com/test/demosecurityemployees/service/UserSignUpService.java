package com.test.demosecurityemployees.service;

import com.test.demosecurityemployees.DTO.UserSignUpDTO;
import com.test.demosecurityemployees.model.User;
import com.test.demosecurityemployees.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserSignUpService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserSignUpService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String registerUser(UserSignUpDTO signUpDTO){
        Optional<User> existingUser = userRepository.findByUsername(signUpDTO.getUsername());
        if(existingUser.isPresent()){
            throw  new RuntimeException("Username already taken.");
        }
        User newUser = new User();
        newUser.setUsername(signUpDTO.getUsername());
        newUser.setPassword(passwordEncoder.encode(signUpDTO.getPassword()));
        userRepository.save(newUser);
        return "User registered successfully";
    }
}
