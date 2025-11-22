package com.example.demo.Pojo;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Update_Pojo {
	
	@NotNull(message="Email must be not null")
	@NotBlank(message="Email must be not blank")
	@Email(message="invalid")
	String email;
	
	@NotNull(message="Password must be not null")
	@NotBlank(message="Password must be not blank")
	@Size(min=3,message="password must contains minimum of 3 characters")
	String password;	
	
	String confirmPassword;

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

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

}
