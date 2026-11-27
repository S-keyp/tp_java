package com.example.tp3;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Example;

@SpringBootApplication
public class Tp3Application {

	private static final Logger logger 
			= LoggerFactory.getLogger(Example.class);
	  
	public static void main(String[] args) {
		logger.info("Example log from {}", Example.class.getSimpleName());
		SpringApplication.run(Tp3Application.class, args);
	}

}
