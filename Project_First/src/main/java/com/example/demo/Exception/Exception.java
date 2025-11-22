 package com.example.demo.Exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class Exception {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,Object>>handleAllExceptions(MethodArgumentNotValidException e)
	{
		Map<String,String> errors=new HashMap<String,String>();
		e.getBindingResult().getFieldErrors().forEach(er->{
			errors.put(er.getField(), er.getDefaultMessage());
		});
		Map<String,Object> fi=new HashMap<String,Object>();
		fi.put("Result","fail");
		fi.put("Reason", errors);
		return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(fi);

		
	}

}
