package com.example.libary_user_service.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginRequestDTO {

	@Email(message ="Invalid format")
	@NotBlank(message ="FristName is required")
	private String email;
	public LoginRequestDTO(@Email(message = "Invalid format") @NotBlank(message = "FristName is required") String email,
			@Size(min = 6, message = "Password must be at least 6 character") @NotBlank(message = "FristName is required") String password) {
		super();
		this.email = email;
		this.password = password;
	}
	public LoginRequestDTO() {
		
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Size(min =6 , message = "Password must be at least 6 character")
	@NotBlank(message ="FristName is required")
	private String password;
}
