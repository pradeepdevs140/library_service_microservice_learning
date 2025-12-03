package com.example.libary_user_service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.libary_user_service.DTO.LoginRequestDTO;
import com.example.libary_user_service.DTO.LoginResponseDTO;
import com.example.libary_user_service.DTO.RegisterRequestDTO;
import com.example.libary_user_service.DTO.UserDTO;
import com.example.libary_user_service.Service.AuthenticationService;
import com.example.libary_user_service.Service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;
	@Autowired
	private AuthenticationService authenticationService;
	@PostMapping("/register/member")
	public ResponseEntity<UserDTO> registerMember(@RequestBody @Valid RegisterRequestDTO registerRequestDTO){
		UserDTO response = userService.registerMember(registerRequestDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@PostMapping("/register/librarian")
	public ResponseEntity<UserDTO> registerlibrarian(@RequestBody @Valid RegisterRequestDTO registerRequestDTO){
		UserDTO response = userService.registerLibrarian(registerRequestDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO>  login(@RequestBody @Valid LoginRequestDTO loginRequestDTO ){
		LoginResponseDTO response = authenticationService.login(loginRequestDTO);
		return ResponseEntity.ok(response);
	}
	@GetMapping("/getprofile")
	public ResponseEntity<UserDTO> getUserInfo(Authentication authentication){
		UserDTO response = userService.getProfileInfo(authentication.getName());
		return ResponseEntity.ok(response);
	}
	
}
