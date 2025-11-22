package com.example.demo.Pojo;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Signup_Pojo {
	@NotNull(message="Name should be not null")
	@NotBlank(message="Name should not be blank")
	@Size(min=3, message="Name should contains minimun of 3 Characters")
	private String name;
	@NotNull(message="Email must be not null")
	@NotBlank(message="Email must be not blank")
	@Email(message="invalid")
	//@Pattern(regexp="", message="Invalid Email expression")
	private String email;
	@NotNull(message="Password must be not null")
	@NotBlank(message="Password must be not blank")
	@Size(min=3,message="password must contains minimum of 3 characters")
	private String password;
	private String confirmPassword;
	private LocalDateTime date=LocalDateTime.now();
	private boolean isActive=true;
	private boolean isEmailVerified=false;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public String getConfirmPassword() {
		return confirmPassword;
	}
	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}
	public LocalDateTime getDate() {
		return date;
	}
	public void setDate(LocalDateTime date) {
		this.date = date;
	}
	public boolean isActive() {
		return isActive;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	public boolean isEmailVerified() {
		return isEmailVerified;
	}
	public void setEmailVerified(boolean isEmailVerified) {
		this.isEmailVerified = isEmailVerified;
	}
	
}
