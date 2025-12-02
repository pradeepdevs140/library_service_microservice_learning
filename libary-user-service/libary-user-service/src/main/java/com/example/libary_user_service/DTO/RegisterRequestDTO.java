package com.example.libary_user_service.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequestDTO {

	public RegisterRequestDTO(@NotBlank(message = "FristName is required") String firstname,
			@NotBlank(message = "LastName is required") String lastname,
			@Email(message = "Invalid format") @NotBlank(message = "email is required") String email,
			@Size(min = 6, message = "Password must be at least 6 character") @NotBlank(message = "password is required") String password) {
		super();
		this.firstname = firstname;
		this.lastname = lastname;
		this.email = email;
		this.password = password;
	}
	public RegisterRequestDTO() {
		
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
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
	@NotBlank(message ="FristName is required")
	private String firstname;
	@NotBlank(message ="LastName is required")
	private String lastname;
	@Email(message = "Invalid format")
	@NotBlank(message ="email is required")
	private String email;
	@Size(min =6 , message ="Password must be at least 6 character")
	@NotBlank(message ="password is required")
	private String password;
	
	
}
