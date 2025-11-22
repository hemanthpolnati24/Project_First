package com.example.demo.Schedule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.demo.Repositry.Signup_Respositry;

@Component
public class UserCount_Scheduler {
	@Autowired
    private Signup_Respositry signupRepository;
	private static final Logger logger = LoggerFactory.getLogger(UserCount_Scheduler.class);
	@Scheduled(fixedRate = 100000)
	public void countUsers(){
		long count=signupRepository.count();
		System.out.println("Total registered user = "+count);
		logger.info("Total count of the exisited Users are : "+count);
	}
}
