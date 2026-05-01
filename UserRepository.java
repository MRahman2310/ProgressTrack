package com.motiur.repo;

import com.motiur.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Login ke waqt user dhundne ke liye
    Optional<User> findByUsername(String username);
}