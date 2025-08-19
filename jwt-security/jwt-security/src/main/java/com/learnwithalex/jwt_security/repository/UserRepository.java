package com.learnwithalex.jwt_security.repository;

import com.learnwithalex.jwt_security.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername (String username);
    //used when you need to store a nullable value as boolean only true or false
    Boolean existsByUsername(String username);

}
