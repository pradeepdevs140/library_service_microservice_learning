package com.example.libary_user_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.libary_user_service.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
 Boolean existingByEmail(String email);
}
