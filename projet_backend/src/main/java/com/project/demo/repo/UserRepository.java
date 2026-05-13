package com.project.demo.repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.project.demo.entity.User;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}