package com.test.demosecurityemployees.service;

import com.test.demosecurityemployees.DTO.UserLogInDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserLoginService {

    @Autowired
    private AuthenticationManager authenticationManager;

    public String userLogin(UserLogInDTO userLogInDTO){
        try{
           Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userLogInDTO.getUsername(),userLogInDTO.getPassword()));
           //we can access the authentication in any other required class
            SecurityContextHolder.getContext().setAuthentication(authentication);
            return "Login Successful.";

        }catch (Exception ex){
            throw new UsernameNotFoundException(("User not found"));
        }
    }
}
