package com.example.libary_user_service.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import com.example.libary_user_service.DTO.LoginRequestDTO;
import com.example.libary_user_service.DTO.LoginResponseDTO;
import com.example.libary_user_service.DTO.UserDTO;
import com.example.libary_user_service.Entity.User;
import com.example.libary_user_service.Repository.UserRepository;

@Service
public class AuthenticationService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${jwt.secret}")
    private String secretkey;

    @Value("${jwt.jwtExpiration}")
    private String jwtExpiration;

    public LoginResponseDTO login(LoginRequestDTO loginrequest) {

        User user = userRepo.findByEmail(loginrequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found!"));

        if (!passwordEncoder.matches(loginrequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = generateToken(user);

        LoginResponseDTO res = new LoginResponseDTO();
        res.setToken(token);
        res.setUser(convertToDTO(user));

        return res;
    }

    public String generateToken(User user) {
        return JWT.create()
                .withSubject(user.getEmail())
                .withClaim("userId", user.getId())
                
                .withIssuedAt(Instant.now())
                .withExpiresAt(
                    Instant.now().plus(Long.parseLong(jwtExpiration), ChronoUnit.SECONDS)
                )
                .sign(Algorithm.HMAC256(secretkey));
    }

    public UserDTO convertToDTO(User user) {
        UserDTO response = new UserDTO();
        response.setId(user.getId());
        response.setCreatedAt(user.getCreatedAt());
        response.setEmail(user.getEmail());
        response.setFirstname(user.getFirstname());
        response.setLastname(user.getLastname());
        response.setActive(user.getActive());
        response.setRole(user.getRole());
        return response;
    }
}
