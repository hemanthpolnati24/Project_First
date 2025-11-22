package com.example.demo.DTO;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Signup_Entity;


@Service	
public class Data_DTO {
	public Map<String,Object> getData(Signup_Entity signup_Entity)
	{
		int id=signup_Entity.getId();
		String name=signup_Entity.getName();
		String email=signup_Entity.getEmail();
		LocalDateTime date=signup_Entity.getDate();
		boolean isActive=signup_Entity.isActive();
		boolean isEmailVerified=signup_Entity.isEmailVerified();
		
		Map<String,Object> response=new HashMap<String,Object>();
		response.put("Id",id);
		response.put("Name", name);
		response.put("Email", email);
		response.put("Date", date);
		response.put("IsEmail Verified", isEmailVerified);
		response.put("IsAccount Active", isActive);
		return response;
	}
	public Map<String,Object>updatePassword(Signup_Entity signup_Entity)
	{
		String email=signup_Entity.getEmail();
		Map<String,Object> response=new HashMap<String,Object>();
		response.put("status", "success");
		response.put("message", "Password updated successfully");
		response.put("Email", email);
		return response;
	}
}
