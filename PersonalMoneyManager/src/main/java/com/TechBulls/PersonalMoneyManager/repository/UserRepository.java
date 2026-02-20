package com.TechBulls.PersonalMoneyManager.repository;

import com.TechBulls.PersonalMoneyManager.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Boolean existsByEmail(String email);

    Boolean existsByEmailAndPassword(String email, String password);

    Optional<User> findByEmail(String email);

}
