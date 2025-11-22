package com.example.demo.Pojo;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserCheck_Pojo {
	@NotNull(message="Email must be not null")
	@NotBlank(message="Email must be not blank")
	@Email(message="invalid")
	String email;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
}
