package com.JwtprojectSpB.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.JwtprojectSpB.ExceptionHandler.HandleException;
import com.JwtprojectSpB.filter.JwtAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class ConfigService {
 @Lazy
 @Autowired
 private JwtAuthenticationFilter filter;
 
 @Autowired
 private HandleException handleException;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	  http.csrf(c-> c.disable())
	  .authorizeHttpRequests(auth->auth.requestMatchers("/s/save","/s/login").permitAll()
	  .requestMatchers("/s/refresh").permitAll()
	  .requestMatchers("/s/getAll").hasRole("ADMIN").anyRequest().authenticated()
      ).exceptionHandling(e->e.authenticationEntryPoint(handleException))
	  .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
      http.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);	  
	  
   return http.build();
		
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

	  
	  }

