package com.example.libary_user_service.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.libary_user_service.DTO.RegisterRequestDTO;
import com.example.libary_user_service.DTO.UserDTO;
import com.example.libary_user_service.Entity.User;
import com.example.libary_user_service.Entity.User.UserRole;
import com.example.libary_user_service.Repository.UserRepository;


@Service
public class UserService {
	@Autowired
	private UserRepository userRepo;

	public UserDTO registerMember(RegisterRequestDTO registerRequestDTO) {
		if(userRepo.existingByEmail(registerRequestDTO.getEmail())) {
			throw new RuntimeException("User Already Exist");
		}
		User user= new User();
		user.setFirstname(registerRequestDTO.getFirstname());
		user.setLastname(registerRequestDTO.getLastname());
		user.setEmail(registerRequestDTO.getEmail());
		user.setCreatedAt(LocalDateTime.now());
		user.setActive(true);
		user.setRole(UserRole.MEMBER);
		User savedUser = userRepo.save(user);
		return  convertToDTO(savedUser);
	}
	
	public UserDTO registerLibrarian(RegisterRequestDTO registerRequestDTO) {
		if(userRepo.existingByEmail(registerRequestDTO.getEmail())) {
			throw new RuntimeException("User Already Exist");
		}
		User user= new User();
		user.setFirstname(registerRequestDTO.getFirstname());
		user.setLastname(registerRequestDTO.getLastname());
		user.setEmail(registerRequestDTO.getEmail());
		user.setCreatedAt(LocalDateTime.now());
		user.setActive(true);
		user.setRole(UserRole.LIBRARIAN);
		User savedUser = userRepo.save(user);
		return  convertToDTO(savedUser);
	}
	public UserDTO getProfileInfo(String email) {
		User user= userRepo.findByEmail(email).orElseThrow(()-> new RuntimeException("User not Found!"));
		return convertToDTO(user);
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
