package com.example.demo.Repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entity.Signup_Entity;

import jakarta.transaction.Transactional;

public interface Signup_Respositry extends JpaRepository<Signup_Entity, Integer> {
	Optional<Signup_Entity> findByEmail(String email);
	
	@Query(value="SELECT * FROM signup_data WHERE email=:email and password=:password",nativeQuery = true)
	Optional<Signup_Entity>loginUser(@Param("email")String email,@Param("password") String password);
	
	
	//@Query(value="SELECT * FROM users WHERE email=:email and password=:password", nativeQuery=true)
	//Optional<Signup_Entity>loginUser(@Param("email")String email,@Param("password")String password);
	
	@Transactional
	@Procedure(procedureName="Signin")
	Optional<Signup_Entity> loginUser1(@Param("email") String email, @Param("password") String password);
}
