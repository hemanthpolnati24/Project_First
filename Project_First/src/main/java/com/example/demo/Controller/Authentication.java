 package com.example.demo.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.Data_DTO;

import com.example.demo.Pojo.Login_Pojo;
import com.example.demo.Pojo.Signup_Pojo;
import com.example.demo.Pojo.Update_Pojo;
import com.example.demo.Pojo.UserCheck_Pojo;
import com.example.demo.Service.Service_Layer;

import jakarta.validation.Valid;
 
@CrossOrigin(origins ="http://127.0.0.1:5500/")

@RestController 
public class Authentication {
	@Autowired
	Service_Layer service_layer;
	@Autowired
	Data_DTO ud;
	@PostMapping("/new_user-signup")
	public Object newUser(@Valid  @RequestBody Signup_Pojo signup_pojo,BindingResult bd)throws Exception 
	{
		/*Map<String,Object> result=new HashMap<String,Object>();
		Map<String,String> errors=new HashMap<String,String>();
		if(bd.hasErrors()==true)
		{
			
			bd.getFieldErrors().forEach(e->{
				errors.put(e.getField(), e.getDefaultMessage());
			});
			result.put("Result", "Fail");
			result.put("Errors", errors);
			return result;
		}
		
		if (!signup_pojo.getPassword().equals(signup_pojo.getConfirmPassword())) {
            errors.put("Error", "Passwords do not match");
            result.put("Result", "fail");
            result.put("Errors", errors);
            return result;
		}							

			Map<String,Object>s=service_layer.Signup(signup_pojo);
			result.put("Result", "Success");
			result.put("Your Details", s);
			
			//return result;
			
			/*Signup_Entity s=service_layer.Signup(signup_pojo);
			Data_DTO dto=new Data_DTO();
			
			result.put("Result", "Success");
			result.put("Your Details", dto);
			return response;
			*/
		
		
		//Map<String,Object> finalresult=ud.getData(s);
		//return finalresult;*/
		Object s=service_layer.Signup(signup_pojo);
		return s;
	}
	@PostMapping("/update-password")
	public Object update_password(@RequestBody Update_Pojo update_pojo) throws Exception
	{
		/*Map<String,Object>response=new HashMap<String,Object>();
		boolean result=service_layer.updatePassword(update_pojo);
		
		
		if(result==true)
		{
			response.put("Result", "Success");
			response.put("Updated Password", update_pojo.getPassword());
			System.out.println("Updated Password : "+update_pojo.getPassword());
			return response;
		}
		else
		{
			response.put("Result", "Fail");
			response.put("Reason", "ID not found");
			
			return response;
		}*/
		
		Object s=service_layer.updatePassword(update_pojo);
		return s;
	}
	@PostMapping("/user-check")
	public String userCheck(@RequestBody UserCheck_Pojo userCheck_pojo)
	{
		System.out.println(userCheck_pojo.getEmail());
		boolean check=service_layer.checkbyUser(userCheck_pojo);
		if(check==true)
		{
			return "Email already exists.";
		}
		else
		{
			return "Email not in use.";
		}
	}
		@ExceptionHandler(Exception.class)
		public ResponseEntity<Object>handleAllExceptions(Exception e)
		{
			Map<String,String> error=new HashMap<String,String>();
			error.put("result","fail");
			error.put("reason", e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
		}
	@PostMapping("/Login-user")
	public ResponseEntity<String> Login(@RequestBody Login_Pojo login_pojo)
	{
		boolean validLogin=service_layer.Login_Validate(login_pojo);
		if(validLogin==true)
		{
			String status= "Login Successfull";
			return ResponseEntity.status(HttpStatus.OK).body(status);
		}
		else
		{
			String status= "Login Failed";
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(status);
		}
	}
	
}
