package com.example.demo.Service;


import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.Data_DTO;
import com.example.demo.Entity.Signup_Entity;
import com.example.demo.Pojo.Login_Pojo;
import com.example.demo.Pojo.Signup_Pojo;
import com.example.demo.Pojo.Update_Pojo;
import com.example.demo.Pojo.UserCheck_Pojo;
import com.example.demo.Repositry.Signup_Respositry;



@Service
public class Service_Layer {
	@Autowired
	private Signup_Respositry sp;
	@Autowired
	Data_DTO dto;
	private static final Logger logger = LoggerFactory.getLogger(Service_Layer.class);

	public Object Signup(Signup_Pojo signup_pojo) throws Exception
	{
		if(signup_pojo.getPassword().equals(signup_pojo.getConfirmPassword()))
		{
			Optional<Signup_Entity> response=sp.findByEmail(signup_pojo.getEmail());
			if(response.isEmpty())
			{
				Signup_Entity user=new Signup_Entity();
				user.setName(signup_pojo.getName());
				user.setEmail(signup_pojo.getEmail());
				user.setPassword(signup_pojo.getPassword());
				user.setDate(signup_pojo.getDate());
				user.setActive(true);
				user.setEmailVerified(true);
				sp.save(user);
			
				logger.info("User Created Successfully.");
		        logger.info("Username: {}", signup_pojo.getName());
		        logger.info("Email: {}", signup_pojo.getEmail());
		        logger.info("Account created at time:{}",signup_pojo.getDate());
		        logger.info("Email Verified {}",signup_pojo.isEmailVerified());
		        logger.info("Account Activited {}",signup_pojo.isActive());
		        
		        return dto.getData(user);
				
			}
			else 
			{
				 throw new Exception("email already available");

			}
		}
		else
		{
			throw new Exception("Password mismatch, Try again!");
		}
		
		
		
	}
	/*public boolean updatePassword(Update_Pojo update_pojo)
	{
		 Map<String, Object> response = new HashMap<>();
		 
		Optional<Signup_Entity>result=sp.findByEmail(update_pojo.getEmail());
		if(result.isPresent()==true)
		{
			Signup_Entity userEntity=result.get();
			userEntity.setPassword(update_pojo.getPassword());
			sp.save(userEntity);
			
			logger.info("Password is updated Successfully for {}",userEntity.getEmail());
			
			
			return true;
		}
		else
		{
			logger.info("Password updated unsuccessfully");
			return false;
		}
	}*/
	
	public Object updatePassword(Update_Pojo update_pojo) throws Exception
	{
		Optional<Signup_Entity>result=sp.findByEmail(update_pojo.getEmail());
		if(result.isPresent()==true)
		{
			if(update_pojo.getPassword().equals(update_pojo.getConfirmPassword()))
			{
				Signup_Entity userEntity=result.get();
				userEntity.setPassword(update_pojo.getPassword());
				sp.save(userEntity);
				return dto.updatePassword(userEntity);
			}
			else
			{
				throw new Exception("Password mismatch, Try again!");
			}
		}
		else
		{
			throw new Exception("email already avilable");
		}
			
	}
	public boolean checkbyUser(UserCheck_Pojo userCheck_pojo)
	{
		Optional<Signup_Entity>response=sp.findByEmail(userCheck_pojo.getEmail());
		if(response.isPresent()==true)
		{
			logger.info(userCheck_pojo.getEmail() + " : Email is already Exisited");
			return true;
			
		}
		else
		{
			logger.info(userCheck_pojo.getEmail() + " : Email is not registered in the website");
			return false;
		}
	}
	public boolean Login_Validate(Login_Pojo login_pojo)
	{
		Optional<Signup_Entity>response=sp.loginUser(login_pojo.getEmail(),login_pojo.getPassword());
		if(response.isPresent()==true)
		{
			Signup_Entity user=response.get();
			logger.info("Login successful for user: {}", user.getEmail());
			logger.info("User Name: {}", user.getName());
			logger.info("User ID: {}", user.getId());
			
			return true;
		}
		else
		{
			logger.warn("Login failed: Invalid email or password for email {}", login_pojo.getEmail());
			return false;
		}
	}
}
