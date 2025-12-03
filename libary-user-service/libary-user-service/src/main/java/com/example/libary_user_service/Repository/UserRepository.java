package com.example.libary_user_service.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.libary_user_service.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
 Boolean existingByEmail(String email);
 Optional<User> findByEmail(String email);
}
