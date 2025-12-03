package com.example.libary_user_service.DTO;

public class LoginResponseDTO {
	
	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public LoginResponseDTO(String token, UserDTO user) {
		super();
		this.token = token;
		this.user = user;
	}
	public LoginResponseDTO() {
		
	}

	public UserDTO getUser() {
		return user;
	}

	public void setUser(UserDTO user) {
		this.user = user;
	}

	private String token;
	
	private UserDTO user;

}
