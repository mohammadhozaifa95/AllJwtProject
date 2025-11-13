package com.JwtprojectSpB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@SpringBootApplication
public class SpringJwtApplication {
	
	public static void main(String[] args) {
		SpringApplication.run(SpringJwtApplication.class, args);
	}

}
