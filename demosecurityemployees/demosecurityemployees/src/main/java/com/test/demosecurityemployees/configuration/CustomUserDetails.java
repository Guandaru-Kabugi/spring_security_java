package com.test.demosecurityemployees.configuration;

import com.test.demosecurityemployees.model.User;
import com.test.demosecurityemployees.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Optional;

@Component
public class CustomUserDetails implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<User> user1 = userRepository.findByUsername(username);
        if (user1.isEmpty()) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

        User user = user1.get();
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.emptyList() // Empty authorities; replace with actual roles/authorities if needed
        );



    }
}
